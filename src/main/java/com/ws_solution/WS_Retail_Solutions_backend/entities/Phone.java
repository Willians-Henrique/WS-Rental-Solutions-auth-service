package com.ws_solution.WS_Retail_Solutions_backend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Entity
@Table(name = "TB_PHONES")
public class Phone {
    @Id
    @EqualsAndHashCode.Include
    @Column(name = "PhoneId", nullable = false)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "UserId", nullable = false)
    private User user;

    @Column(name = "Type", nullable = false, length = 20)
    private String type;

    @Column(name = "Number", nullable = false, length = 20)
    private String number;

    @CreationTimestamp
    @Column(name = "StartDate", nullable = false)
    private LocalDateTime startDate;

    @Column(name = "EndDate")
    private LocalDateTime endDate;

    @Column(name = "IsActive")
    private Boolean isActive = true;

}