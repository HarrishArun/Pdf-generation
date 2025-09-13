package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Data
@Entity
@Table(name = "rms")
public class RM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rm_id")
    private Integer rmId;
    private String name;
    private String email;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "rm_clients",
            joinColumns = @JoinColumn(name = "rm_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id"))
    private Set<Client> clients;
}