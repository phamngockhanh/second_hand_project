package com.kainmvc.second_hand_be.controller;

import com.kainmvc.second_hand_be.entity.SellerApplication;
import com.kainmvc.second_hand_be.service.ISellerApplicationService;
import com.kainmvc.second_hand_be.service.impl.SellerApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SellerApplicationController {
    private final SellerApplicationService sellerApplicationService;

    public SellerApplicationController(SellerApplicationService sellerApplicationService) {
        this.sellerApplicationService = sellerApplicationService;
    }

    @PostMapping("/customer/seller-applications/{userId}")
    public ResponseEntity<SellerApplication> createApplication(
            @PathVariable Long userId,
            @RequestBody SellerApplication request
    ) {
        return ResponseEntity.ok(sellerApplicationService.createApplication(userId, request));
    }

    @PutMapping("/admin/seller-applications{appId}/review")
    public ResponseEntity<SellerApplication> reviewApplication(
            @PathVariable Long appId,
            @RequestParam Long adminId,
            @RequestParam boolean approve
    ) {
        return ResponseEntity.ok(sellerApplicationService.reviewApplication(appId, adminId, approve));
    }

    @GetMapping("/admin/seller-applications")
    public ResponseEntity<List<SellerApplication>> getAll() {
        return ResponseEntity.ok(sellerApplicationService.getAll());
    }

    @GetMapping("/admin/seller-applications/pending")
    public ResponseEntity<List<SellerApplication>> getPending() {
        return ResponseEntity.ok(sellerApplicationService.getPendingApplications());
    }
}
