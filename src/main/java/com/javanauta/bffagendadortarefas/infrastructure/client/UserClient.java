package com.javanauta.bffagendadortarefas.infrastructure.client;

import com.javanauta.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.javanauta.bffagendadortarefas.business.dto.in.PhoneDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.PhoneDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.UserDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.ViaCepDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UserClient {

    @GetMapping
    UserDTOResponse findUserByEmail(@RequestParam("email") String email,
                                    @RequestHeader("Authorization") String token);

    //Metodo criado para salvar usuário
    @PostMapping
    UserDTOResponse saveUser(@RequestBody UserDTORequest dto);


    //Metodo criado para realizar login, rebece o email,senha para realizar a autenticação
    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO dto);


    @DeleteMapping("/{email}")
    void deleteUserByEmail(@PathVariable String email,
                           @RequestHeader("Authorization") String token);

    @PutMapping
    UserDTOResponse updateUserData(@RequestBody UserDTORequest dto,
                                   @RequestHeader("Authorization") String token);


    @PutMapping("/endereco")
    AddressDTOResponse updateAddress(@RequestBody AddressDTORequest dto,
                                     @RequestParam("id") Long id,
                                     @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    PhoneDTOResponse updatePhone(@RequestBody PhoneDTORequest dto,
                                 @RequestParam("id") Long id,
                                 @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    AddressDTOResponse saveAddress(@RequestBody AddressDTORequest dto,
                                   @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    PhoneDTOResponse savePhone(@RequestBody PhoneDTORequest dto,
                               @RequestHeader("Authorization") String token);


    @GetMapping("/endereco/{cep}")
    ViaCepDTOResponse findAddressByPostalCode(@PathVariable("cep") String postalCode);

}
