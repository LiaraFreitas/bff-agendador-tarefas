package com.javanauta.bffagendadortarefas.business.dto.out;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder //Conversor de dados
public class UserDTOResponse {
//São o meio de campo de entrada e saída de dados
//É usado para os expor os dados de uma forma que seja possível filtrar o que não
//deve ser exposto para os clientes, o servidor irá filtrar e expor apenas o que é importante
//Podem ser tanto de Request quando recebem os dados ou como Response quando eles respondem os dados

    @JsonProperty("nome")
    private String name;
    private String email;
    @JsonProperty("senha")
    private String password;
    @JsonProperty("enderecos")
    private List<AddressDTOResponse> addresses;
    @JsonProperty("telefones")
    private List<PhoneDTOResponse> phones;
}
