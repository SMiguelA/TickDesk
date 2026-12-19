package com.HelpDesk.TickDesk.persistance.entities.user;
import com.HelpDesk.TickDesk.persistance.entities.TicketEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "agent_user")
@Getter
@Setter
@NoArgsConstructor
public class AgentUserEntity{

    @Id
    @Column(name = "user_id")
    private UUID userId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ElementCollection
    @CollectionTable(
            name = "agent_monthly_aht",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @MapKeyColumn(name = "year_month", length = 7)
    @Column(nullable = false, name = "avg_aht_value")
    private Map<YearMonth, Long> aht = new HashMap<>();

    @Column(nullable = false)
    private float qa = 0;

    @Column(nullable = false)
    private float csat;

    @OneToMany(mappedBy = "agent", fetch = FetchType.LAZY)
    private List<TicketEntity> ticketHistory;
}
