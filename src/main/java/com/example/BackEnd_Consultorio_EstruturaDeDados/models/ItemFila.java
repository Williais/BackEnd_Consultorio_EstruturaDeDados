package com.example.BackEnd_Consultorio_EstruturaDeDados.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ItemFila {
    private Paciente paciente;
    private LocalDateTime horarioEntrada;
    private String tipoFila;
}