package br.com.meusistema.api.service;

import br.com.meusistema.api.dtos.ClienteRequestDTO;
import br.com.meusistema.api.dtos.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {
    ClienteResponseDTO criarCliente(ClienteRequestDTO clienteRequestDTO);
    List<ClienteResponseDTO> listarClientes();
    ClienteResponseDTO buscarClientePorId(Long id);
    ClienteResponseDTO atualizarClientePorId(Long id, ClienteRequestDTO clienteRequestDTO);
    void deletarClientePorId(Long id);
}
