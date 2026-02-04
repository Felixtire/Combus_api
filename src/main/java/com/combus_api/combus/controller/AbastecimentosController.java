package com.combus_api.combus.controller;

import com.combus_api.combus.model.dto.DadosAtualizacaoAbastecimento;
import com.combus_api.combus.model.dto.DadosCadastroAbastecimento;
import com.combus_api.combus.model.entities.Abastecimentos;
import com.combus_api.combus.service.AbastecimentosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/abastecimentos")
public class AbastecimentosController {

    @Autowired
    private AbastecimentosService abastecimentosService;

    @PostMapping
    public ResponseEntity<Abastecimentos> cadastrar(@RequestBody @Valid DadosCadastroAbastecimento dados){
        var a = abastecimentosService.cadastrar(dados);
        return ResponseEntity.accepted().body(a);
    }

    @GetMapping
    public ResponseEntity<List<Abastecimentos>> listar(){
        var list = abastecimentosService.listarTodos();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Abastecimentos> buscarPorId(@PathVariable Long id){
        var opt = abastecimentosService.buscarPorId(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Abastecimentos> atualizar(@RequestBody @Valid DadosAtualizacaoAbastecimento dados){
        var opt = abastecimentosService.atualizar(dados);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        abastecimentosService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
