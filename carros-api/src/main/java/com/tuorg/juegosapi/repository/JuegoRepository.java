package com.tuorg.juegosapi.repository;

import com.tuorg.juegosapi.model.Juego;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JuegoRepository extends ReactiveCrudRepository<Juego, Long> {
}
