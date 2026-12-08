package com.example.BackEnd_Consultorio_EstruturaDeDados.services;

import com.example.BackEnd_Consultorio_EstruturaDeDados.dao.PacienteDao;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Paciente;
import com.example.BackEnd_Consultorio_EstruturaDeDados.utils.TabelaHash;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PacienteService {

    private final PacienteDao pacienteDao;
    private final TabelaHash<String, Paciente> tabelaPacientes;

    public PacienteService(PacienteDao pacienteDao) {
        this.pacienteDao = pacienteDao;
        this.tabelaPacientes = new TabelaHash<>(32);
    }

    @PostConstruct
    public void carregarTabelaHash() {
        List<Paciente> pacientes = pacienteDao.findAll();
        for (Paciente p : pacientes) {
            tabelaPacientes.put(p.getCpf(), p);
        }
    }

    public Paciente cadastrar(Paciente paciente) {
        if (tabelaPacientes.contemChave(paciente.getCpf())) {
            throw new IllegalArgumentException("Já existe um paciente cadastrado com este CPF.");
        }
        Paciente salvo = pacienteDao.save(paciente);
        tabelaPacientes.put(salvo.getCpf(), salvo);
        return salvo;
    }

    public List<Paciente> listarTodos() {
        Object[] itens = tabelaPacientes.obterTodos();
        List<Paciente> resultado = new ArrayList<>();
        for (int i = 0; i < itens.length; i++) {
            resultado.add((Paciente) itens[i]);
        }
        return resultado;
    }

    public Paciente buscarPorCpf(String cpf) {
        Paciente paciente = tabelaPacientes.get(cpf);
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não encontrado.");
        }
        return paciente;
    }

    public Paciente atualizar(String cpf, Paciente dadosAtualizados) {
        Paciente existente = buscarPorCpf(cpf);
        existente.setNome(dadosAtualizados.getNome());
        existente.setEmail(dadosAtualizados.getEmail());
        existente.setCep(dadosAtualizados.getCep());
        existente.setTelefone(dadosAtualizados.getTelefone());
        existente.setDataNascimento(dadosAtualizados.getDataNascimento());
        existente.setIsPCD(dadosAtualizados.getIsPCD());

        Paciente salvo = pacienteDao.save(existente);
        tabelaPacientes.put(salvo.getCpf(), salvo);
        return salvo;
    }

    public void remover(String cpf) {
        Paciente existente = buscarPorCpf(cpf);
        pacienteDao.delete(existente);
        tabelaPacientes.remove(cpf);
    }
}