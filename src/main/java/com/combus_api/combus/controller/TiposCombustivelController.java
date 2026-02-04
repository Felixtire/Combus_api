package com.combus_api.combus.controller;


import com.combus_api.combus.model.dto.DadosAtualizacaoTipoCombustivel;
import com.combus_api.combus.model.dto.DadosCadastroTipoCombustivel;
import com.combus_api.combus.model.entities.TipoCombustivel;
import com.combus_api.combus.service.TiposService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos")
public class TiposCombustivelController {

    @Autowired
    private TiposService tiposService;

    @PostMapping
    public ResponseEntity<TipoCombustivel> cadastrarTipo(@RequestBody @Valid DadosCadastroTipoCombustivel dados){

        var tipoCombustivel = tiposService.cadastrar(dados);

        return ResponseEntity.accepted().body(tipoCombustivel);
    }

    @GetMapping
    public ResponseEntity<List<TipoCombustivel>> listar(){
        var list = tiposService.listarTodos();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoCombustivel> buscarPorId(@PathVariable Long id){
        var opt = tiposService.buscarPorId(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<TipoCombustivel> atualizar(@RequestBody @Valid DadosAtualizacaoTipoCombustivel dados){
        var opt = tiposService.atualizar(dados);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        tiposService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
