package com.example.BackEnd_Consultorio_EstruturaDeDados.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue
    private UUID id;

    private String nome;
    private String email;

    @Column(unique = true, nullable = false)
    private String cpf;

    private String cep;
    private String telefone;
    private LocalDate dataNascimento;
    private Boolean isPCD;

    public boolean isPreferencial() {
        boolean idoso = dataNascimento != null &&
                Period.between(dataNascimento, LocalDate.now()).getYears() >= 60;
        boolean pcd = Boolean.TRUE.equals(isPCD);
        return idoso || pcd;
    }
}