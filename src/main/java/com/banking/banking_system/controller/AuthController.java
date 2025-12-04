package com.banking.banking_system.controller;
import com.banking.banking_system.dto.request.LoginDTO;
import com.banking.banking_system.dto.response.AuthResponseDTO;
import com.banking.banking_system.model.User;
import com.banking.banking_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.banking.banking_system.service.AuthService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user){
        return ResponseEntity.ok(authService.register(user));
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginDTO loginDTO){


        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();

        String token = authService.logIn(username, password);

        User user = userRepository.findByUsername(username).orElseThrow(()->new RuntimeException("User not found."));

        AuthResponseDTO response = new AuthResponseDTO(token, user.getRole().name());

        return ResponseEntity.ok(response);


    }


}

