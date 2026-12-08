package com.example.BackEnd_Consultorio_EstruturaDeDados.dao;

import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Atendimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AtendimentoDao extends JpaRepository<Atendimento, UUID> {
    List<Atendimento> findByPacienteCpfOrderByDataDescHoraDesc(String cpf);
}