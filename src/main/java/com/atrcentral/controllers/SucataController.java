package com.atrcentral.controllers;

import com.atrcentral.model.Sucata;
import com.atrcentral.services.SucataServices;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController // @RestController define que esta classe lida com requisições HTTP e retorna JSON
@RequestMapping("/api/v1/sucatas") // @RequestMapping define a rota base para todos os métodos abaixo
public class SucataController {

    // Injeção de Dependência via Construtor
    private final SucataServices service;
    public SucataController(SucataServices service){
        this.service = service;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Sucata> findAll(){
        return service.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Sucata findById(@PathVariable("id") Long id){
        return service.findById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Sucata create(@RequestBody Sucata sucata){
        return service.create(sucata);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Sucata update(@RequestBody Sucata sucata){
        return service.update(sucata);
    }

    @DeleteMapping(value = "/{id}")
    public void delete(@PathVariable("id") Long id){
        service.delete(id);
    }

    @GetMapping("/filtro-data")
    public ResponseEntity<List<Sucata>> buscarPorPeriodo(
            @RequestParam("inicio") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate inicio,
            @RequestParam("fim") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate fim) {

        // Convertemos LocalDate (apenas data) para LocalDateTime (data e hora) para o Service processar
        List<Sucata> lista = service.findByPeriodo(inicio.atStartOfDay(), fim.atStartOfDay());

        return ResponseEntity.ok(lista);
    }
}
