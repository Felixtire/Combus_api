package com.combus_api.combus.repositories;

import com.combus_api.combus.model.entities.TipoCombustivel;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoCombustiveRepository extends JpaRepository<TipoCombustivel, Long> {
}
