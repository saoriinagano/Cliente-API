package com.example.saori.br.controllers;


import com.example.saori.br.entities.Cliente;
import com.example.saori.br.dtos.ClienteRequestDTO;
import com.example.saori.br.dtos.ClienteResponseDTO;
import com.example.saori.br.services.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin("*") // Essencial para o fetch do Front-end funcionar
@Tag(name = "Clientes", description = "Endpoints para gerenciamento de clientes")
public class ClienteController {

    private final ClienteService clienteService;

    // Injeção de Dependência via Construtor
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // C - Cadastrar Cliente
    @Operation(summary = "Cadastrar novo cliente", description = "Salva um cliente no banco e retorna o DTO com ID")
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> cadastrar(@RequestBody ClienteRequestDTO dto) {
        // Agora chamando o método salvar do Service corretamente
        ClienteResponseDTO salvo = clienteService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
    // R - Listar Todos
    @Operation(summary = "Listar todos os clientes")
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(clienteService.listar());
    }

    // R - Buscar Cliente por Nome (Query Method)
    @Operation(summary = "Buscar cliente por nome")
    @GetMapping("/busca")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(clienteService.buscarPorNome(nome));
    }
}
