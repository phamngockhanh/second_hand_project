package com.kainmvc.second_hand_be.entity;

import com.kainmvc.second_hand_be.enums.UserStatus;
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
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    @Column(unique = true)
    private String email;
    private String userName;
    private String passwordHash;
    private String phone;
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date createDate;
    private String googleId;
    @Column(name="status")
    private UserStatus status = UserStatus.ACTIVE;
    @ManyToOne
    @JoinColumn(name="user_action_id")
    private UserAction userAction;

}
