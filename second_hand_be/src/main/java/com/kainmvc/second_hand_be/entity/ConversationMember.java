package com.kainmvc.second_hand_be.entity;

import com.kainmvc.second_hand_be.enums.ConversationRole;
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
public class ConversationMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name="conversation_id")
    private Conversation conversation;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date joinedAt;
    @Column(name="conversation_role")
    private ConversationRole conversationRole;
}
