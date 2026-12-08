package com.example.BackEnd_Consultorio_EstruturaDeDados.dtos;

import com.example.BackEnd_Consultorio_EstruturaDeDados.models.ItemFila;

import java.util.List;

public record StatusFilaResponse(
        List<ItemFila> filaPreferencial,
        List<ItemFila> filaComum,
        ItemFila proximoAtendimento,
        String regraAlternancia,
        int totalAguardando,
        long atendidosHoje
) {
}