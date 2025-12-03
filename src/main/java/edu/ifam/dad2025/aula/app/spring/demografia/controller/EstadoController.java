package edu.ifam.dad2025.aula.app.spring.demografia.controller;

import edu.ifam.dad2025.aula.app.spring.demografia.model.Estado;
import edu.ifam.dad2025.aula.app.spring.demografia.repository.EstadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/estados")
public class EstadoController {

    @Autowired
    public EstadoRepository estadoRepository;

    @GetMapping
    public ResponseEntity<List<Estado>> list () {
        return ResponseEntity.ok(estadoRepository.findAll());
    }


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Estado> create(@RequestBody Estado estado){
        Estado estadoNovo = estadoRepository.save(estado);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(estadoNovo.getId())
                .toUri();

        return ResponseEntity.created(uri).body(estadoNovo);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Estado> getById(Long id){
        Optional<Estado> possivelEstado = estadoRepository.findById(id);

        if (possivelEstado.isPresent()) {
            return ResponseEntity.ok(possivelEstado.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
