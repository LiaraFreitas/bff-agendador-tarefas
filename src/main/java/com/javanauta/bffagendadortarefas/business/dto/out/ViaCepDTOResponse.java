package com.javanauta.bffagendadortarefas.business.dto.out;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ViaCepDTOResponse {

    @JsonProperty("cep")
    private String postalCode;
    @JsonProperty("logradouro")
    private String street;
    @JsonProperty("complemento")
    private String complement;
    @JsonProperty("unidade")
    private String unit;
    @JsonProperty("bairro")
    private String neighborhood;
    @JsonProperty("localidade")
    private String locality;
    @JsonProperty("uf")
    private String stateAbbreviation;
    @JsonProperty("estado")
    private String state;
    @JsonProperty("regiao")
    private String region;
    @JsonProperty("ibge")
    private String ibgeCode;
    @JsonProperty("gia")
    private String giaCode;
    @JsonProperty("ddd")
    private String areaCode;
    @JsonProperty("siafi")
    private String siafiCode;



}
