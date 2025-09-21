package br.com.meusistema.api.dtos;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String cpf,
        EnderecoDTO endereco
) {
}