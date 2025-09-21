package br.com.meusistema.api.mapper;

import br.com.meusistema.api.dtos.ClienteRequestDTO;
import br.com.meusistema.api.dtos.ClienteResponseDTO;
import br.com.meusistema.api.dtos.EnderecoDTO;
import br.com.meusistema.api.model.Cliente;
import br.com.meusistema.api.model.Endereco;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteRequestDTO clienteRequestDTO);
    ClienteResponseDTO toDTO(Cliente cliente);

    Endereco toEntity(EnderecoDTO enderecoDTO);
    EnderecoDTO toDTO(Endereco endereco);
}