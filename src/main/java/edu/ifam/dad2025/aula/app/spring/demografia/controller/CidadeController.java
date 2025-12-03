package edu.ifam.dad2025.aula.app.spring.demografia.controller;

import edu.ifam.dad2025.aula.app.spring.demografia.model.Cidade;
import edu.ifam.dad2025.aula.app.spring.demografia.model.Estado;
import edu.ifam.dad2025.aula.app.spring.demografia.repository.CidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cidades")
public class CidadeController {

    @Autowired
    private CidadeRepository cidadeRepository;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Cidade>> list() {
        return ResponseEntity.ok(cidadeRepository.findAll());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Cidade> create(@RequestBody Cidade cidade){
        Cidade cidadeNova = cidadeRepository.save(cidade);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(cidadeNova.getId())
                .toUri();

        return ResponseEntity.created(uri).body(cidadeNova);
    }
}
