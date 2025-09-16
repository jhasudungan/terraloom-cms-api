package com.jeremiahsihombing.terraloom.terraloomcmsapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "accounts")
@NoArgsConstructor
@AllArgsConstructor
public class Account extends BaseEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "account_id_seq")
    @SequenceGenerator(
            name = "account_id_seq",
            sequenceName = "account_id_sequence",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "username", nullable = false, length = 200)
    private String username;

    @Column(name = "display_name", nullable = false, length = 100)
    private String displayName;

    @Column(name = "email", nullable = false, length = 200)
    private String email;

    @Column(name = "login_password", nullable = false, length = 200)
    private String loginPassword;

    @Column(name = "registered_address", nullable = false, length = 200)
    private String registeredAddress;

    // Relationship - Account had many order
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();

}
