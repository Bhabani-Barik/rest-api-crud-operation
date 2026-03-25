package com.managementsystem.management_system.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="agent_personal_details")
@Data
public class AgentPersonalDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="agent_id", nullable = false)
    private Long agentId;

    @Column(name="first_name", nullable = false)
    private String firstName;

    @Column(name="middle_name", nullable = false)
    private String middleName;

    @Column(name="last_name", nullable = false)
    private String lastName;

    @Column(name="gender", nullable = false)
    private String gender;

    @Column(name="mobile_number", nullable = false)
    private String mobileNumber;

    @Column(name="advance_fee_amount", nullable = false)
    private BigDecimal advanceFeeAmount = BigDecimal.ZERO;

    @CreationTimestamp
    @Column(name="created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @UpdateTimestamp
    @Column(name="updated_date")
    private LocalDateTime updatedDate;

    // NoArgsConstructor
    public AgentPersonalDetailsEntity() {
    }

    public AgentPersonalDetailsEntity(Long agentId, String firstName, String middleName, String lastName, String gender, String mobileNumber, BigDecimal advanceFeeAmount, LocalDateTime createdDate, LocalDateTime updatedDate) {
        this.agentId = agentId;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.advanceFeeAmount = advanceFeeAmount;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
}
