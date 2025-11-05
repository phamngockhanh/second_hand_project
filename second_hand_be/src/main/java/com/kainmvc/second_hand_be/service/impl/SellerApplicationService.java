package com.kainmvc.second_hand_be.service.impl;

import com.kainmvc.second_hand_be.entity.Role;
import com.kainmvc.second_hand_be.entity.SellerApplication;
import com.kainmvc.second_hand_be.entity.User;
import com.kainmvc.second_hand_be.enums.SellerApplicationStatus;
import com.kainmvc.second_hand_be.repository.IRoleRepository;
import com.kainmvc.second_hand_be.repository.ISellerApplicationRepository;
import com.kainmvc.second_hand_be.repository.IUserRepository;
import com.kainmvc.second_hand_be.service.ISellerApplicationService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SellerApplicationService implements ISellerApplicationService {
    public final ISellerApplicationRepository sellerApplicationRepository;
    public final IUserRepository userRepository;
    public final IRoleRepository roleRepository;

    public SellerApplicationService(ISellerApplicationRepository sellerApplicationRepository, IUserRepository userRepository, IRoleRepository roleRepository) {
        this.sellerApplicationRepository = sellerApplicationRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public SellerApplication createApplication(Long userId, SellerApplication request) {
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        Optional<SellerApplication> existing = sellerApplicationRepository.findByUserId(userId)
                .stream()
                .filter(app -> app.getSellerApplicationStatus() == SellerApplicationStatus.PENDING)
                .findFirst();
        if (existing.isPresent()) {
            throw new RuntimeException("Bạn đã gửi đơn đăng ký và đang chờ duyệt!");
        }
        request.setUser(user);
        request.setSellerApplicationStatus(SellerApplicationStatus.PENDING);
        return sellerApplicationRepository.save(request);
    }

    @Override
    public SellerApplication reviewApplication(Long appId, Long adminId, boolean approve) {
        SellerApplication application = sellerApplicationRepository.findById(appId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        application.setReviewBy(admin);
        application.setReviewAt(new Date());
        application.setSellerApplicationStatus(
                approve ? SellerApplicationStatus.APPROVE : SellerApplicationStatus.REJECTED
        );
        sellerApplicationRepository.save(application);

        if (approve) {
            Role sellerRole = roleRepository.findByRoleName("Seller")
                    .orElseThrow(() -> new RuntimeException("Role 'Seller' not found"));
            User user = application.getUser();
            user.setRole(sellerRole);
            userRepository.save(user);
        }

        return application;
    }

    @Override
    public List<SellerApplication> getAll() {
        return sellerApplicationRepository.findAll();
    }

    @Override
    public List<SellerApplication> getPendingApplications() {
        return sellerApplicationRepository.findBySellerApplicationStatus(SellerApplicationStatus.PENDING);
    }
}
