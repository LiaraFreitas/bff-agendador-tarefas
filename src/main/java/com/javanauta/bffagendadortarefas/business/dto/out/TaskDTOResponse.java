package com.javanauta.bffagendadortarefas.business.dto.out;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.javanauta.bffagendadortarefas.business.enums.NotificationStatusEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;


import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDTOResponse {

    private String id;
    @JsonProperty("descricao")
    private String description;
    @JsonProperty("nomeTarefa")
    private String taskName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataCriacao")
    private LocalDateTime creationDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataEvento")
    private LocalDateTime eventDate;
    @JsonProperty("emailUsuario")
    private String userEmail;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @JsonProperty("dataAlteracao")
    private LocalDateTime updateDate;
    @JsonProperty("statusNotificacaoEnum")
    private NotificationStatusEnum notificationStatus;
}
