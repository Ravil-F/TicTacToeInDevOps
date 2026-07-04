package com.example.tictactoe.web.model;

@RestController
@RestMapping("/auth")
public class AuthController {
    private String AuthService authService;

    public AuthController(String authService) {
        AuthService = authService;
    }

    @GetMapping("register")
    public Map<String, String> register(@RequestBody SingUpRequest request) {
        Map<String, String> res = new HashMap<>();

        if(authServive.registration(res.getUsername(), res.getPassword()));
            res.put("message", "User registered successfully");
        else  res.put("message", "User already exists");

        return res;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestHeader String authRequest) {
        UUID id = authService.login(authRequest);
        Map<String, String> res = new HashMap<>();

        if(id != null) {
            res.put("id", id.toString());
            res.put("message", "User logged in successfully");
        }
        else {
            res.put("message", "Invalid username or password");
        }

        return res;

    }
}