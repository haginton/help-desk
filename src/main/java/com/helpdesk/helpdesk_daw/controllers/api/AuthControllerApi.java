package com.helpdesk.helpdesk_daw.controllers.api;

import com.helpdesk.helpdesk_daw.dto.LoginDto;
import com.helpdesk.helpdesk_daw.interfaces.UserService;
import com.helpdesk.helpdesk_daw.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthControllerApi {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<String> loginController(@RequestBody LoginDto loginDto){
        Optional<User> userFound = userService.findByEmail(loginDto.getUser());

        if (userFound.isPresent()){
            if (passwordEncoder.matches(loginDto.getPassword(), userFound.get().getPassword())){
                return ResponseEntity.ok("Login ok");
            }else{
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Constraseña incorrecta");
            }
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("usuario no encontrado");
        }
    }
}
