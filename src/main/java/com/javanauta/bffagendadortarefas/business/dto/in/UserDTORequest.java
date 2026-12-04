package com.javanauta.bffagendadortarefas.business.dto.in;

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
@Builder
public class UserDTORequest {

    private String email;
    @JsonProperty("senha")
    private String password;
    @JsonProperty("nome")
    private String name;
    @JsonProperty("enderecos")
    private List<AddressDTORequest> addresses;
    @JsonProperty("telefones")
    private List<PhoneDTORequest> phones;
}
