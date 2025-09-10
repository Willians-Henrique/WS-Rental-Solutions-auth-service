package com.ws_solution.WS_Retail_Solutions_backend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Entity
@Table(name = "TB_USERS")
public class User implements UserDetails {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "UserId", nullable = false)
    private UUID id;

    @Column(name = "Name", nullable = false, length = 100)
    private String name;

    @Column(name = "CPF", nullable = false, unique = true, length = 11)
    private String cpf;

    @Column(name = "RG", nullable = false, length = 20)
    private String rg;

    @Column(name = "IssuingAuthority", nullable = false, length = 50)
    private String issuingAuthority;

    @Column(name = "RGIssuingState", nullable = false, length = 2)
    private String rgIssuingState;

    @Column(name = "Email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "Password", nullable = false, length = 255)
    private String password;

    @Column(name = "MaritalStatus", nullable = false, length = 50)
    private String maritalStatus;

    @ManyToOne
    @JoinColumn(name = "RoleId", nullable = false)
    private Role role;

    @Column(name = "Nationality", nullable = false, length = 50)
    private String nationality;

    @Column(name = "Avatar", length = 255)
    private String avatar;

    @Column(name = "Status", length = 20)
    private String status = "active";

    @Column(name = "MustChangePassword")
    private Boolean mustChangePassword = true;

    @CreationTimestamp
    @Column(name = "CreatedAt", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "CreatedBy", length = 100)
    private String createdBy = "SYSTEM";

    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private List<Address> addresses;

    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private List<Phone> phones;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}