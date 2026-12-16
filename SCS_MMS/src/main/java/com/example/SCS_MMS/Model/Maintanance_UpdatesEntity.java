package com.example.SCS_MMS.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "maintenance_updates")
@Getter
@Setter
public class Maintanance_UpdatesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "update_id")
    private Long updateId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id")
    private Service_requestsEntity request;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id")
    private UsersEntity technician;

    @Column(name = "update_description", columnDefinition = "TEXT")
    private String updateDescription;

    @Column(name = "updated_status", length = 30)
    private String updatedStatus;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
