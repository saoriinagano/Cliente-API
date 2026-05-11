package com.example.saori.br.services;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.saori.br.entities.Cliente;
import com.example.saori.br.dtos.ClienteRequestDTO;
import com.example.saori.br.dtos.ClienteResponseDTO;
import com.example.saori.br.repositories.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;

	@Autowired
	 ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public ClienteResponseDTO salvar(ClienteRequestDTO dto) {
        // REGRA DE NEGÓCIO: Email deve ser válido (conter @)
        if (dto.getEmail() == null || !dto.getEmail().contains("@")) {
            throw new RuntimeException("Email inválido: deve conter o caractere '@'");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());

        Cliente salvo = clienteRepository.save(cliente);
        return new ClienteResponseDTO(salvo.getIdCliente(), salvo.getNome(), salvo.getEmail());
    }

    // LISTAR TODOS
    public List<ClienteResponseDTO> listar() {
        return clienteRepository.findAll().stream()
                .map(c -> new ClienteResponseDTO(c.getIdCliente(), c.getNome(), c.getEmail()))
                .collect(Collectors.toList());
    }

    // QUERY METHOD: Buscar por Nome
    public List<ClienteResponseDTO> buscarPorNome(String nome) {
        return clienteRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(c -> new ClienteResponseDTO(c.getIdCliente(), c.getNome(), c.getEmail()))
                .collect(Collectors.toList());
    }
}

