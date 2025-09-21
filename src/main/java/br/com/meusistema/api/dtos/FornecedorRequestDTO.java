package br.com.meusistema.api.dtos;

import br.com.meusistema.api.enums.TipoFornecedorEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FornecedorRequestDTO(
        @NotBlank(message = "Nome fantasia é obrigatório")
        String nomeFantasia,

        @Email(message = "E-mail inválido")
        @NotBlank(message = "Email é obrigatório")
        String email,

        @NotBlank(message = "CNPJ é obrigatório")
        String cnpj,

        @NotNull(message = "Informe o endereço")
        EnderecoDTO endereco,

        @NotNull(message = "Informe o tipo do fornecedor")
        TipoFornecedorEnum tipoFornecedor
) {
}
