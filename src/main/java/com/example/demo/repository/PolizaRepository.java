package com.example.demo.repository;

import com.example.demo.model.EstadoPoliza;
import com.example.demo.model.Poliza;
import com.example.demo.model.TipoPoliza;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {
    List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);
}
