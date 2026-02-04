package com.combus_api.combus.controller;

import com.combus_api.combus.model.dto.DadosAtualizacaoBomba;
import com.combus_api.combus.model.dto.DadosCadastroBomba;
import com.combus_api.combus.model.entities.BombaCombustivel;
import com.combus_api.combus.service.BombasService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bombas")
public class BombasController {

    @Autowired
    private BombasService bombasService;

    @PostMapping
    public ResponseEntity<BombaCombustivel> cadastrar(@RequestBody @Valid DadosCadastroBomba dados){
        var bomba = bombasService.cadastrar(dados);
        return ResponseEntity.accepted().body(bomba);
    }

    @GetMapping
    public ResponseEntity<List<BombaCombustivel>> listar(){
        var list = bombasService.listarTodos();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombaCombustivel> buscarPorId(@PathVariable Long id){
        var opt = bombasService.buscarPorId(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<BombaCombustivel> atualizar(@RequestBody @Valid DadosAtualizacaoBomba dados){
        var opt = bombasService.atualizar(dados);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        bombasService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
