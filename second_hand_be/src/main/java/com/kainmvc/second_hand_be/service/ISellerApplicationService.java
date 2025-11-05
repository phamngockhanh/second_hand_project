package com.kainmvc.second_hand_be.service;

import com.kainmvc.second_hand_be.entity.SellerApplication;

import java.util.List;

public interface ISellerApplicationService {
    SellerApplication createApplication(Long userId, SellerApplication request);
    SellerApplication reviewApplication(Long appId, Long adminId, boolean approve);
    List<SellerApplication> getAll();
    List<SellerApplication> getPendingApplications();
}
