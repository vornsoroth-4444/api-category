package org.soroth.procuctapi.features.auth.restcontroller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.soroth.procuctapi.features.auth.AuthService;
import org.soroth.procuctapi.features.auth.dto.RegisterRequest;
import org.soroth.procuctapi.features.auth.dto.RegisterResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthRestController {
    private final AuthService authService;

    @PostMapping("/register")
   public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
       return authService.register(request);
   }
}
