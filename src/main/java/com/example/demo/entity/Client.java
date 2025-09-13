package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Data
@Entity
@Table(name = "clients")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    private Integer clientId;
    private String name;
    private String email;
    private String accountNumber;
    private String preferredLanguage;

    @ManyToMany(mappedBy = "clients")
    private Set<RM> rms;
}