package com.tuorg.juegosapi.controller;

import com.tuorg.juegosapi.model.Juego;
import com.tuorg.juegosapi.service.JuegoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/juegos")
public class JuegoController {
    private final JuegoService service;

    public JuegoController(JuegoService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Juego> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Mono<Juego> obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Juego> crear(@RequestBody @Valid Juego juego) {
        return service.crear(juego);
    }

    @PutMapping("/{id}")
    public Mono<Juego> actualizar(@PathVariable Long id, @RequestBody Juego juego) {
        return service.actualizar(id, juego);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}
