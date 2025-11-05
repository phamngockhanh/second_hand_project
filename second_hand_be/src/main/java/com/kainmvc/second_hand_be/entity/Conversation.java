package com.kainmvc.second_hand_be.entity;

import com.kainmvc.second_hand_be.enums.TypeConversation;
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
public class Conversation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    private String title;
    @Column(name="type")
    private TypeConversation typeConversation;
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
