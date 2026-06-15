package com.atrcentral.repository;

import com.atrcentral.model.Sucata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SucataRepository extends JpaRepository<Sucata, Long> {

    List<Sucata> findByDataSucBetween(LocalDateTime dataInicio, LocalDateTime dataFim);

}
