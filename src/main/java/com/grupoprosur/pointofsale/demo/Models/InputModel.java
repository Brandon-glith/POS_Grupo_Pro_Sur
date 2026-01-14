package com.grupoprosur.pointofsale.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "input")
public class InputModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ingredietName;
    private BigDecimal stock;
    private boolean active;
    private String imagePath;
    private String unitMeasurement;
    private BigDecimal content;
    @Column(name = "date_of_entry")
    private LocalDateTime dateOfEntry;
    @Enumerated(EnumType.STRING)
    private InputType inputType;
    private BigDecimal unitPrice;

}
