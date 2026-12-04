package com.cespedes.pasteleria.repository;

import com.cespedes.pasteleria.domain.Postre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostreRepository extends JpaRepository<Postre, Integer> {
}
