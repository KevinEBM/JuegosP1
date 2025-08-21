package com.tuorg.juegosapi.service;

import com.tuorg.juegosapi.model.Juego;
import com.tuorg.juegosapi.repository.JuegoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class JuegoService {
    private final JuegoRepository repository;

    public JuegoService(JuegoRepository repository) {
        this.repository = repository;
    }

    public Flux<Juego> listar() {
        return repository.findAll();
    }

    public Mono<Juego> obtener(Long id) {
        return repository.findById(id);
    }

    public Mono<Juego> crear(Juego juego) {
        return repository.save(juego);
    }

    public Mono<Juego> actualizar(Long id, Juego juego) {
        return repository.findById(id)
                .flatMap(j -> {
                    j.setNombre(juego.getNombre());
                    j.setGenero(juego.getGenero());
                    j.setPrecio(juego.getPrecio());
                    j.setPlataforma(juego.getPlataforma());
                    return repository.save(j);
                });
    }

    public Mono<Void> eliminar(Long id) {
        return repository.deleteById(id);
    }
}
