package com.tuorg.carrosapi.repository;

import com.tuorg.carrosapi.model.Juego;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JuegoRepository extends ReactiveCrudRepository<Juego, Long> {
}
