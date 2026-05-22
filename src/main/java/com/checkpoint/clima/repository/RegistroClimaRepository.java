package com.checkpoint.clima.repository;

import com.checkpoint.clima.model.RegistroClima;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroClimaRepository extends JpaRepository<RegistroClima, Long> {
}
