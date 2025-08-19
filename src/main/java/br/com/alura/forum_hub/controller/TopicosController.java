package br.com.alura.forum_hub.controller;

import br.com.alura.forum_hub.domain.topico.AtualizacaoDadosTopico;
import br.com.alura.forum_hub.domain.topico.CadastroDadosTopico;
import br.com.alura.forum_hub.domain.topico.DetalhamentoDadosTopico;
import br.com.alura.forum_hub.domain.topico.ListaDadosTopico;
import br.com.alura.forum_hub.domain.topico.TopicoService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicosController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<DetalhamentoDadosTopico> cadastrar(@RequestBody @Valid CadastroDadosTopico dados, UriComponentsBuilder uriBuilder) {
        DetalhamentoDadosTopico dto = topicoService.cadastrar(dados);
        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(dto.id()).toUri();

        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<ListaDadosTopico>> listar(@PageableDefault(size = 10, sort = {"dataCriacao"}, direction = Sort.Direction.ASC) Pageable paginacao) {
        var page = topicoService.listar(paginacao);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    public ResponseEntity<DetalhamentoDadosTopico> atualizar(@RequestBody @Valid AtualizacaoDadosTopico dados) {
        var topicoAtualizado = topicoService.atualizar(dados);
        return ResponseEntity.ok(topicoAtualizado);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        var topico = topicoService.detalhar(id);
        return ResponseEntity.ok(topico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id) {
        topicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}