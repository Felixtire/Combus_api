package com.combus_api.combus.model.entities;


import com.combus_api.combus.model.dto.DadosCadastroTipoCombustivel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Table(name = "tipo_combustivel")
@Entity(name = "TipoCombustivel")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class TipoCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCombustivel;

    private BigDecimal precoLitro;

    @OneToMany(mappedBy = "nomeCombustivel")
    private List<BombaCombustivel> bombas;


    public TipoCombustivel(DadosCadastroTipoCombustivel dados) {

        this.nomeCombustivel = dados.nome();
        this.precoLitro = dados.preco();
    }
}
