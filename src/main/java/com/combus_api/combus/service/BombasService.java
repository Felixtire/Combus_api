package com.combus_api.combus.service;

import com.combus_api.combus.model.dto.DadosAtualizacaoBomba;
import com.combus_api.combus.model.dto.DadosCadastroBomba;
import com.combus_api.combus.model.entities.BombaCombustivel;
import com.combus_api.combus.model.entities.TipoCombustivel;
import com.combus_api.combus.repositories.BombasRepository;
import com.combus_api.combus.repositories.TipoCombustiveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BombasService {

    @Autowired
    private BombasRepository bombasRepository;

    @Autowired
    private TipoCombustiveRepository tiposRepository;

    @Transactional
    public BombaCombustivel cadastrar(DadosCadastroBomba dados){
        BombaCombustivel bomba = new BombaCombustivel();
        bomba.setNomeDaBomba(dados.nomeDaBomba());
        Optional<TipoCombustivel> tipo = tiposRepository.findById(dados.tipoCombustivelId());
        tipo.ifPresent(bomba::setNomeCombustivel);
        return bombasRepository.save(bomba);
    }

    public List<BombaCombustivel> listarTodos(){
        return bombasRepository.findAll();
    }

    public Optional<BombaCombustivel> buscarPorId(Long id){
        return bombasRepository.findById(id);
    }

    @Transactional
    public Optional<BombaCombustivel> atualizar(DadosAtualizacaoBomba dados){
        var opt = bombasRepository.findById(dados.id());
        if(opt.isEmpty()) return Optional.empty();
        var bomba = opt.get();
        if(dados.nomeDaBomba() != null) bomba.setNomeDaBomba(dados.nomeDaBomba());
        if(dados.tipoCombustivelId() != null) tiposRepository.findById(dados.tipoCombustivelId()).ifPresent(bomba::setNomeCombustivel);
        bombasRepository.save(bomba);
        return Optional.of(bomba);
    }

    @Transactional
    public void excluir(Long id){
        bombasRepository.deleteById(id);
    }
}

