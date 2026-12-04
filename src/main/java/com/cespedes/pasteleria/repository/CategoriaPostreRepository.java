package com.cespedes.pasteleria.repository;

import com.cespedes.pasteleria.domain.CategoriaPostre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaPostreRepository extends JpaRepository<CategoriaPostre, Integer> {
}
