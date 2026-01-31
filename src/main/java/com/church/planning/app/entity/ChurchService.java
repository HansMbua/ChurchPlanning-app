package com.church.planning.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "church_service")
@Builder
public class ChurchService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @Column(name = "date")
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private ServiceStatus serviceStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private ChurchMember assignedMember;

    @Column(name = "church_sermon")
    private String churchSermon;
}
