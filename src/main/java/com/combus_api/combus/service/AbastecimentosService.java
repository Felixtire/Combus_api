package com.combus_api.combus.service;

import com.combus_api.combus.model.dto.DadosAtualizacaoAbastecimento;
import com.combus_api.combus.model.dto.DadosCadastroAbastecimento;
import com.combus_api.combus.model.entities.Abastecimentos;
import com.combus_api.combus.model.entities.BombaCombustivel;
import com.combus_api.combus.repositories.AbastecimentosRepository;
import com.combus_api.combus.repositories.BombasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AbastecimentosService {

    @Autowired
    private AbastecimentosRepository abastecimentosRepository;

    @Autowired
    private BombasRepository bombasRepository;

    @Transactional
    public Abastecimentos cadastrar(DadosCadastroAbastecimento dados){
        Abastecimentos a = new Abastecimentos();
        bombasRepository.findById(dados.bombaCombustivelId()).ifPresent(a::setBombaCombustivel);
        a.setDataAbastecimento(dados.dataAbastecimento());
        a.setQuantidadeEmValor(dados.quantidadeEmValor());
        a.setLitragem(dados.litragem());
        return abastecimentosRepository.save(a);
    }

    public List<Abastecimentos> listarTodos(){
        return abastecimentosRepository.findAll();
    }

    public Optional<Abastecimentos> buscarPorId(Long id){
        return abastecimentosRepository.findById(id);
    }

    @Transactional
    public Optional<Abastecimentos> atualizar(DadosAtualizacaoAbastecimento dados){
        var opt = abastecimentosRepository.findById(dados.id());
        if(opt.isEmpty()) return Optional.empty();
        var a = opt.get();
        if(dados.bombaCombustivelId() != null) bombasRepository.findById(dados.bombaCombustivelId()).ifPresent(a::setBombaCombustivel);
        if(dados.dataAbastecimento() != null) a.setDataAbastecimento(dados.dataAbastecimento());
        if(dados.quantidadeEmValor() != null) a.setQuantidadeEmValor(dados.quantidadeEmValor());
        if(dados.litragem() != null) a.setLitragem(dados.litragem());
        abastecimentosRepository.save(a);
        return Optional.of(a);
    }

    @Transactional
    public void excluir(Long id){
        abastecimentosRepository.deleteById(id);
    }
}

