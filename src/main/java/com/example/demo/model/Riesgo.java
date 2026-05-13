package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Riesgo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String descripcion;
    private BigDecimal canonMensual;
    private BigDecimal primaTotal;
    
    @Enumerated(EnumType.STRING)
    private EstadoRiesgo estado;
    
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "poliza_id")
    private Poliza poliza;
}
