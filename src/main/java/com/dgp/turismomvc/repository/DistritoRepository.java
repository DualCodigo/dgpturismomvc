package com.dgp.turismomvc.repository;

import com.dgp.turismomvc.domain.Distrito;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de distritos.
 */
public interface DistritoRepository extends MongoRepository<Distrito, String> {
    List<Distrito> findAllByOrderByDistritoNAsc();
    Optional<Distrito> findByDistritoN(Integer distritoN);
}
