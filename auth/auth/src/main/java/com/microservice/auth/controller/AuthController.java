package com.microservice.auth.controller;

import com.microservice.auth.jwtutil.JwtUtility;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtility jwtUtility;
    public AuthController(JwtUtility jwtUtility)
    {
        this.jwtUtility=jwtUtility;
    }
    @GetMapping("/admin")
    public String getToken()
    {
        return jwtUtility.generateToken("admin","ADMIN");
    }
    @GetMapping("/trader")
    public String getUserToken()
    {
        return jwtUtility.generateToken("trader","TRADER");
    }
    @GetMapping("/viewer")
    public String getViewerToken() {
        return jwtUtility.generateToken("viewer", "VIEWER");
    }
    @GetMapping("/validate")
    public boolean validateToken(@RequestParam("token") String token)
    {
        return jwtUtility.validateToken(token);
    }
    @GetMapping("/extractrole")
    public String extractRole(@RequestParam("token")String token)
    {
        return jwtUtility.extracrRole(token);
    }
}
