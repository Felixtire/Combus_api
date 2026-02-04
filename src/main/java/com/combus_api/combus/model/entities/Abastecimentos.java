package com.combus_api.combus.model.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
@Table(name = "abastecimentos")
@Entity(name = "Abastecimentos")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Abastecimentos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bomba_combustivel_id")
    private BombaCombustivel bombaCombustivel;

    private Date dataAbastecimento;

    private BigDecimal quantidadeEmValor;;

    private Double litragem;


}
