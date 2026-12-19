package com.HelpDesk.TickDesk.persistance.entities.utils;

import com.HelpDesk.TickDesk.persistance.entities.user.UserEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "motifications")
public class NotificationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "notification_id")
    private UUID notificationId;

    @Column(nullable = false, name = "customer_id")
    private UUID customerId;

    @JsonIgnore
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private UserEntity customer;

    @Column(nullable = false)
    private String message;

    private boolean read = false;

    @Column(nullable = false, columnDefinition = "TIMESTAMPTZ", updatable = false)
    private OffsetDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        if(this.createdAt == null) this.createdAt = OffsetDateTime.now();
    }
}
