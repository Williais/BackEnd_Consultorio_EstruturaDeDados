package com.example.BackEnd_Consultorio_EstruturaDeDados.services;

import com.example.BackEnd_Consultorio_EstruturaDeDados.dao.AtendimentoDao;
import com.example.BackEnd_Consultorio_EstruturaDeDados.dtos.StatusFilaResponse;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Atendimento;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.ItemFila;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Paciente;
import com.example.BackEnd_Consultorio_EstruturaDeDados.utils.FilaCircular;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class FilaService {

    private final PacienteService pacienteService;
    private final AtendimentoDao atendimentoDao;
    private final FilaCircular<ItemFila> filaPreferencial;
    private final FilaCircular<ItemFila> filaComum;
    private boolean vezPreferencial;

    public FilaService(PacienteService pacienteService, AtendimentoDao atendimentoDao) {
        this.pacienteService = pacienteService;
        this.atendimentoDao = atendimentoDao;
        this.filaPreferencial = new FilaCircular<>(100);
        this.filaComum = new FilaCircular<>(100);
        this.vezPreferencial = true;
    }

    public ItemFila adicionarNaFila(String cpf) {
        Paciente paciente = pacienteService.buscarPorCpf(cpf);

        boolean jaEstaNaFila = filaPreferencial.contem(i -> i.getPaciente().getCpf().equals(cpf))
                || filaComum.contem(i -> i.getPaciente().getCpf().equals(cpf));

        if (jaEstaNaFila) {
            throw new IllegalArgumentException("Paciente já está aguardando na fila.");
        }

        boolean preferencial = paciente.isPreferencial();
        String tipoFila = preferencial ? "PREFERENCIAL" : "COMUM";
        ItemFila item = new ItemFila(paciente, LocalDateTime.now(), tipoFila);

        boolean inserido = preferencial
                ? filaPreferencial.enfileirar(item)
                : filaComum.enfileirar(item);

        if (!inserido) {
            throw new IllegalStateException("A fila atingiu a capacidade máxima.");
        }

        return item;
    }

    public Atendimento chamarProximo(String medico, String descricao) {
        ItemFila chamado;

        if (filaPreferencial.estaVazia() && filaComum.estaVazia()) {
            throw new IllegalStateException("Não há pacientes aguardando na fila.");
        }

        if (vezPreferencial) {
            if (!filaPreferencial.estaVazia()) {
                chamado = filaPreferencial.desenfileirar();
                vezPreferencial = false;
            } else {
                chamado = filaComum.desenfileirar();
            }
        } else {
            if (!filaComum.estaVazia()) {
                chamado = filaComum.desenfileirar();
                vezPreferencial = true;
            } else {
                chamado = filaPreferencial.desenfileirar();
            }
        }

        Atendimento atendimento = new Atendimento();
        atendimento.setPaciente(chamado.getPaciente());
        atendimento.setData(LocalDate.now());
        atendimento.setHora(LocalTime.now());
        atendimento.setMedico(medico);
        atendimento.setDescricao(descricao);
        atendimento.setTipoFila(chamado.getTipoFila());

        return atendimentoDao.save(atendimento);
    }

    public void removerDaFila(String cpf) {
        boolean removidoPref = filaPreferencial.remover(i -> i.getPaciente().getCpf().equals(cpf));
        boolean removidoComum = filaComum.remover(i -> i.getPaciente().getCpf().equals(cpf));

        if (!removidoPref && !removidoComum) {
            throw new IllegalArgumentException("Paciente não encontrado em nenhuma fila.");
        }
    }

    public StatusFilaResponse consultarStatus() {
        ItemFila proximo = null;
        if (vezPreferencial) {
            proximo = !filaPreferencial.estaVazia() ? filaPreferencial.espiar() : filaComum.espiar();
        } else {
            proximo = !filaComum.estaVazia() ? filaComum.espiar() : filaPreferencial.espiar();
        }

        long atendidosHoje = atendimentoDao.findAll().stream()
                .filter(a -> LocalDate.now().equals(a.getData()))
                .count();

        return new StatusFilaResponse(
                filaPreferencial.listarTodos(),
                filaComum.listarTodos(),
                proximo,
                vezPreferencial ? "Preferencial" : "Comum",
                filaPreferencial.getTamanho() + filaComum.getTamanho(),
                atendidosHoje
        );
    }

    public List<Atendimento> listarHistoricoGeral() {
        return atendimentoDao.findAll();
    }

    public List<Atendimento> listarHistoricoPorCpf(String cpf) {
        return atendimentoDao.findByPacienteCpfOrderByDataDescHoraDesc(cpf);
    }
}