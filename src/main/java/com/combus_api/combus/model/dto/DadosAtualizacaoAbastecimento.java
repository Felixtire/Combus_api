package com.combus_api.combus.model.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

public record DadosAtualizacaoAbastecimento(@NotNull Long id, Long bombaCombustivelId, Date dataAbastecimento, BigDecimal quantidadeEmValor, Double litragem) {
}

