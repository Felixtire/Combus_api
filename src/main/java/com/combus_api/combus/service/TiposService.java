package com.combus_api.combus.service;


import com.combus_api.combus.model.dto.DadosAtualizacaoTipoCombustivel;
import com.combus_api.combus.model.dto.DadosCadastroTipoCombustivel;
import com.combus_api.combus.model.entities.TipoCombustivel;
import com.combus_api.combus.repositories.TipoCombustiveRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TiposService {

    @Autowired
    private TipoCombustiveRepository tipoCombustivelRepository;

    @Transactional
    public TipoCombustivel cadastrar(DadosCadastroTipoCombustivel dados) {
        var tipoCombustivel = new TipoCombustivel(dados);
        tipoCombustivelRepository.save(tipoCombustivel);
        return tipoCombustivel;
    }

    public List<TipoCombustivel> listarTodos(){
        return tipoCombustivelRepository.findAll();
    }

    public Optional<TipoCombustivel> buscarPorId(Long id){
        return tipoCombustivelRepository.findById(id);
    }

    @Transactional
    public Optional<TipoCombustivel> atualizar(DadosAtualizacaoTipoCombustivel dados){
        var opt = tipoCombustivelRepository.findById(dados.id());
        if(opt.isEmpty()) return Optional.empty();
        var tipo = opt.get();
        if(dados.nome() != null) tipo.setNomeCombustivel(dados.nome());
        if(dados.preco() != null) tipo.setPrecoLitro(dados.preco());
        tipoCombustivelRepository.save(tipo);
        return Optional.of(tipo);
    }

    @Transactional
    public void excluir(Long id){
        tipoCombustivelRepository.deleteById(id);
    }
}
