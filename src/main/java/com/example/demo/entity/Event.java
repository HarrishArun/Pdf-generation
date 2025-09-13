package com.example.demo.entity;

import com.example.demo.entity.Client;
import com.example.demo.entity.Product;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private Integer eventId;

    @ManyToOne   //
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)//Many events → One product
    @JoinColumn(name = "product_id")
    private Product product;

    private String eventType;
    private String eventDescription;
    private String status;
    private LocalDate eventDate;
}