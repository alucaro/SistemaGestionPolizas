package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Poliza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroPoliza;
    
    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;
    
    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;
    
    private Integer vigenciaMeses;
    private BigDecimal canonMensual;
    private BigDecimal primaTotal;
    
    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Riesgo> riesgos = new ArrayList<>();

    public void addRiesgo(Riesgo riesgo) {
        riesgos.add(riesgo);
        riesgo.setPoliza(this);
    }
}
