package com.combus_api.combus.model.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Table(name = "bomba_combustivel")
@Entity(name = "BombaCombustivel")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class BombaCombustivel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeDaBomba;

    @ManyToOne
    @JoinColumn(name = "tipo_combustivel_id")
    private TipoCombustivel nomeCombustivel;

    @OneToMany(mappedBy = "bombaCombustivel")
    private List<Abastecimentos> abastecimentos;





}
