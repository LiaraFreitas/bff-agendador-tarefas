package com.javanauta.bffagendadortarefas.business;
import com.javanauta.bffagendadortarefas.business.dto.in.AddressDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.javanauta.bffagendadortarefas.business.dto.in.PhoneDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.in.UserDTORequest;
import com.javanauta.bffagendadortarefas.business.dto.out.AddressDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.PhoneDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.UserDTOResponse;
import com.javanauta.bffagendadortarefas.business.dto.out.ViaCepDTOResponse;
import com.javanauta.bffagendadortarefas.infrastructure.client.UserClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

        private final UserClient client;

        public UserDTOResponse saveUser(UserDTORequest dto) {
               return client.saveUser(dto);

        }


        public String loginUser(LoginRequestDTO dto) {
                return client.login(dto);
        }


        public UserDTOResponse findUserByEmail(String email, String token) {
               return client.findUserByEmail(email, token);
        }

        public void deleteUserByEmail(String email, String token) {
                 client.deleteUserByEmail(email, token);
        }

        public UserDTOResponse updateUserData(String token, UserDTORequest dto) {
                return client.updateUserData(dto, token);

        }


        public AddressDTOResponse updateAddress(Long addressId, AddressDTORequest dto, String token) {
           return client.updateAddress(dto, addressId, token);
        }


        public PhoneDTOResponse updatePhone(Long phoneId, PhoneDTORequest dto, String token) {
              return client.updatePhone(dto, phoneId, token);
        }

        //Recebe o token e o EnderecoDTO
        public AddressDTOResponse saveAddress(String token, AddressDTORequest dto) {
            return client.saveAddress(dto, token);
        }

        public PhoneDTOResponse savePhone(String token, PhoneDTORequest dto) {
              return client.savePhone(dto, token);
        }

        public ViaCepDTOResponse findAddressByPostalCode(String postalCode) {
            return client.findAddressByPostalCode(postalCode);
        }
}
