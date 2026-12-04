package com.javanauta.bffagendadortarefas.infrastructure.client.config;

import com.javanauta.bffagendadortarefas.infrastructure.exceptions.BusinessException;
import com.javanauta.bffagendadortarefas.infrastructure.exceptions.ConflictException;
import com.javanauta.bffagendadortarefas.infrastructure.exceptions.IllegalArgumentException;
import com.javanauta.bffagendadortarefas.infrastructure.exceptions.ResourceNotFoundException;
import com.javanauta.bffagendadortarefas.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class FeignError implements ErrorDecoder {

    public static final String ERROR = "Erro: ";

    @Override
    public Exception decode(String methodKey, Response response) {

        String errorMessage = readErrorMessage(response);


        switch (response.status()) {
            case 409:
                return new ConflictException(ERROR + errorMessage);
            case 403:
                return new ResourceNotFoundException(ERROR + errorMessage);
            case 401:
                return new UnauthorizedException(ERROR + errorMessage);
            case 400:
                return new IllegalArgumentException(ERROR + errorMessage);
            default:
                return new BusinessException(ERROR + errorMessage);

        }

    }
        private String readErrorMessage(Response response){
            //Vai transformar o body em uma string
            try {
                if (Objects.isNull(response.body())) {
                    return "";
                }
                return new String(response.body().asInputStream().readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


}
