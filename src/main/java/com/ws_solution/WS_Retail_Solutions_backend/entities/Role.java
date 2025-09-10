package com.ws_solution.WS_Retail_Solutions_backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Entity
@Table(name = "TB_ROLES")
public class Role {
    @Id
    @EqualsAndHashCode.Include
    @Column(name = "RoleId", nullable = false)
    private UUID id;

    @Column(name = "NameRole", nullable = false, length = 100)
    private String nameRole;

    @OneToMany(mappedBy = "role")
    @ToString.Exclude
    private List<User> users;
}

