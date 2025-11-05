package com.kainmvc.second_hand_be.entity;

import com.kainmvc.second_hand_be.enums.TargetType;
import com.kainmvc.second_hand_be.enums.UserActionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class UserAction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;
    @Column(name="type")
    private UserActionType userActionType = UserActionType.LOGIN;
    private String reason;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    private Long targetId;
    @Column(name="target_type")
    private TargetType targetType;

}
