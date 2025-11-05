package com.kainmvc.second_hand_be.entity;

import com.kainmvc.second_hand_be.enums.SellerApplicationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class SellerApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    private String fullName;
    private String phone;
    private String identityCard;
    private String shopName;
    private String documentUrl;
    private String description;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @CreationTimestamp
    private Date reviewAt;
    @ManyToOne
    @JoinColumn(name = "review_by")
    private User reviewBy;
    @Column(name = "status")
    private SellerApplicationStatus sellerApplicationStatus;
}
