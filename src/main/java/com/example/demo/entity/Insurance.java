package com.statementgeneration.model;

import com.example.demo.entity.Product;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "insurance")
@PrimaryKeyJoinColumn(name = "product_id")
public class Insurance extends Product {
    private String policyNumber;
    private BigDecimal premiumAmount;
    private LocalDate premiumDueDate;
}