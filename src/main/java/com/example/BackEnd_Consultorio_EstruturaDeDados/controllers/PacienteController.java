package com.example.BackEnd_Consultorio_EstruturaDeDados.controllers;

import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Atendimento;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Paciente;
import com.example.BackEnd_Consultorio_EstruturaDeDados.services.FilaService;
import com.example.BackEnd_Consultorio_EstruturaDeDados.services.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {

    private final PacienteService pacienteService;
    private final FilaService filaService;

    public PacienteController(PacienteService pacienteService, FilaService filaService) {
        this.pacienteService = pacienteService;
        this.filaService = filaService;
    }

    @PostMapping
    public ResponseEntity<Paciente> cadastrar(@RequestBody Paciente paciente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.cadastrar(paciente));
    }

    @GetMapping
    public ResponseEntity<List<Paciente>> listarTodos() {
        return ResponseEntity.ok(pacienteService.listarTodos());
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<Paciente> buscarPorCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(pacienteService.buscarPorCpf(cpf));
    }

    @PutMapping("/{cpf}")
    public ResponseEntity<Paciente> atualizar(@PathVariable String cpf, @RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteService.atualizar(cpf, paciente));
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> remover(@PathVariable String cpf) {
        pacienteService.remover(cpf);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{cpf}/atendimentos")
    public ResponseEntity<List<Atendimento>> listarAtendimentos(@PathVariable String cpf) {
        return ResponseEntity.ok(filaService.listarHistoricoPorCpf(cpf));
    }
}