package com.HelpDesk.TickDesk.persistance.entities;

import com.HelpDesk.TickDesk.persistance.entities.enums.Priority;
import com.HelpDesk.TickDesk.persistance.entities.enums.Status;
import com.HelpDesk.TickDesk.persistance.entities.user.AgentUserEntity;
import com.HelpDesk.TickDesk.persistance.entities.user.UserEntity;
import com.HelpDesk.TickDesk.persistance.entities.utils.CategoryEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ticket_id")
    private UUID ticketId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority = Priority.LOW;


    @Column(nullable = false, name = "category_id")
    private UUID categoryId;

    @JsonIgnore
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", referencedColumnName = "category_id", insertable = false, updatable = false)
    private CategoryEntity category;


    @Column(nullable = false, name = "customer_id")
    private UUID customerId;

    @JsonIgnore
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private UserEntity customer;


    @Column(name = "agent_id")
    private UUID agentId;

    @JsonIgnore
    @Setter(AccessLevel.NONE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private AgentUserEntity agent;


    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MessageEntity> messages = new ArrayList<>();

    @Column(nullable = false, columnDefinition = "TIMESTAMPTZ", updatable = false)
    private OffsetDateTime createdAt;

    @Column(columnDefinition = "TIMESTAMPTZ")
    private OffsetDateTime closedAt;

    @PrePersist
    protected void onCreate(){
        if(this.createdAt == null) this.createdAt = OffsetDateTime.now();
    }
}
