package com.HelpDesk.TickDesk.persistance.entities.utils;

import com.HelpDesk.TickDesk.persistance.entities.MessageEntity;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
public class Attachment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "attachment_id")
    private UUID attachmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "message_id")
    private MessageEntity message;

    @Column(nullable = false, columnDefinition = "TIMESTAMPTZ", updatable = false)
    private OffsetDateTime createdAt;

    private String fileName;
    private String fileUrl;
    private String fileType;
    private Long sizeBytes;

    @PrePersist
    protected void onCreate(){
        if(this.createdAt == null) this.createdAt = OffsetDateTime.now();
    }
}
