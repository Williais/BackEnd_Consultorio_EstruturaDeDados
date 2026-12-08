package com.example.BackEnd_Consultorio_EstruturaDeDados.controllers;

import com.example.BackEnd_Consultorio_EstruturaDeDados.dtos.ChamarProximoRequest;
import com.example.BackEnd_Consultorio_EstruturaDeDados.dtos.StatusFilaResponse;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.Atendimento;
import com.example.BackEnd_Consultorio_EstruturaDeDados.models.ItemFila;
import com.example.BackEnd_Consultorio_EstruturaDeDados.services.FilaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fila")
@CrossOrigin(origins = "*")
public class FilaController {

    private final FilaService filaService;

    public FilaController(FilaService filaService) {
        this.filaService = filaService;
    }

    @GetMapping
    public ResponseEntity<StatusFilaResponse> consultarFila() {
        return ResponseEntity.ok(filaService.consultarStatus());
    }

    @PostMapping("/{cpf}")
    public ResponseEntity<ItemFila> adicionarNaFila(@PathVariable String cpf) {
        return ResponseEntity.ok(filaService.adicionarNaFila(cpf));
    }

    @PostMapping("/chamar")
    public ResponseEntity<Atendimento> chamarProximo(@RequestBody ChamarProximoRequest request) {
        return ResponseEntity.ok(filaService.chamarProximo(request.medico(), request.descricao()));
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> removerDaFila(@PathVariable String cpf) {
        filaService.removerDaFila(cpf);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/historico")
    public ResponseEntity<List<Atendimento>> listarHistorico() {
        return ResponseEntity.ok(filaService.listarHistoricoGeral());
    }
}