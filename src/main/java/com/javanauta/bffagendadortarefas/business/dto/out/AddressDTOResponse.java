package com.javanauta.bffagendadortarefas.business.dto.out;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressDTOResponse {

    private Long id;
    @JsonProperty("rua")
    private String street;
    @JsonProperty("numero")
    private Long number;
    @JsonProperty("complemento")
    private String complement;
    @JsonProperty("cidade")
    private String city;
    @JsonProperty("estado")
    private String state;
    @JsonProperty("cep")
    private String postalCode;


}
