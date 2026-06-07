package session20_bai1.ptit_cntt1_it211_session20_bai1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.dto.AuthResponse;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.dto.LoginDTO;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.dto.RegisterDTO;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.entity.Employee;
import session20_bai1.ptit_cntt1_it211_session20_bai1.service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public Employee register(@RequestBody RegisterDTO registerDTO) {
        return userService.register(registerDTO);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginDTO request) {
        return userService.login(request);
    }
}