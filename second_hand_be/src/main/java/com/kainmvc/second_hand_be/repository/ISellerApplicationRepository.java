package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.SellerApplication;
import com.kainmvc.second_hand_be.enums.SellerApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ISellerApplicationRepository extends JpaRepository<SellerApplication, Long> {
    List<SellerApplication> findBySellerApplicationStatus(SellerApplicationStatus status);
    List<SellerApplication> findByUserId(Long userId);
}
