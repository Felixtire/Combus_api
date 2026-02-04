package com.combus_api.combus.repositories;

import com.combus_api.combus.model.entities.BombaCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombasRepository extends JpaRepository<BombaCombustivel, Long> {
}

