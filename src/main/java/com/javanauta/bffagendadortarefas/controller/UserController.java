package com.javanauta.bffagendadortarefas.controller;



import com.javanauta.bffagendadortarefas.business.UserService;
import com.javanauta.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.javanauta.bffagendadortarefas.business.dto.in.PhoneDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.PhoneDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.UserDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.ViaCepDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "Usuário", description = "Cadastro e login e usuários")
public class UserController {


    private final UserService userService;

    @PostMapping
    @Operation(summary = "Salvar Usuários", description = "Cria um novo usuário")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "409", description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<UserDTOResponse> saveUser(@RequestBody UserDTORequest dto) {
        return ResponseEntity.ok(userService.saveUser(dto));
    }

    //Metodo criado para realizar login, rebece o email,senha para realizar a autenticação
    @PostMapping("/login")
    @Operation(summary = "Login de Usuários", description = "Login do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public String login(@RequestBody LoginRequestDTO dto){
       return userService.loginUser(dto);
    }

    //Metodo reponsável por buscar as informações do usuário ao passar o email
    @GetMapping
    @Operation(summary = "Buscar dados de Usuários por email", description = "Buscar dados do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")

    public ResponseEntity<UserDTOResponse> findUserByEmail(@RequestParam("email") String email,
                                                           @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.findUserByEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "Deleta Usuários por ID", description = "Deleta Usuários")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<Void> deleteUserByEmail(@PathVariable String email,
                                                  @RequestHeader(name = "Authorization", required = false) String token) {
        userService.deleteUserByEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation(summary = "Atualiza Dados de Usuários", description = "Atualizar Dados de Usuarios")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não cadastrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<UserDTOResponse> updateUserData(@RequestBody UserDTORequest dto,
                                                          @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updateUserData(token, dto));
    }

    @PutMapping("/address")
    @Operation(summary = "Atualiza Endereços de Usuários",
            description = "Atualiza endereços de usuário")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<AddressDTOResponse> updateAddress(@RequestBody AddressDTORequest dto,
                                                              @RequestParam("id") Long id,
                                                              @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updateAddress(id, dto, token));
    }

    @PutMapping("/phone")
    @Operation(summary = "Atualiza Telefones de Usuários",
            description = "Atualiza telefone de usuário")
    @ApiResponse(responseCode = "200", description = "Telefone atualizado com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<PhoneDTOResponse> updatePhone(@RequestBody PhoneDTORequest dto,
                                                               @RequestParam("id") Long id,
                                                               @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.updatePhone(id, dto, token));
    }

    @PostMapping("/address")
    @Operation(summary = "Salva Endereço de Usuários",
            description = "Salva Endereço de usuário")
    @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<AddressDTOResponse> saveAddress(@RequestBody AddressDTORequest dto,
                                                          @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.saveAddress(token, dto));
    }

    @PostMapping("/phone")
    @Operation(summary = "Salva Telefones de Usuários",
            description = "Salva telefone de usuário")
    @ApiResponse(responseCode = "200", description = "Telefone salvo com sucesso")
    @ApiResponse(responseCode = "403", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    public ResponseEntity<PhoneDTOResponse> savePhone(@RequestBody PhoneDTORequest dto,
                                                      @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(userService.savePhone(token, dto));
    }


    @GetMapping("/address/{cep}")
    @Operation(summary = "Busca endereço por CEP",
            description = "Busca dados de endereco buscando um CEP")
    @ApiResponse(responseCode = "200", description = "Dados de endereço retornados com sucesso")
    @ApiResponse(responseCode = "400", description = "CEP inválido")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<ViaCepDTOResponse> findAddress(@PathVariable("cep") String postalCode) {
        return ResponseEntity.ok(userService.findAddressByPostalCode(postalCode));
    }
}
