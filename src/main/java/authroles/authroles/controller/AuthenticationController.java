package authroles.authroles.controller;

import authroles.authroles.entities.MyUser;
import authroles.authroles.entities.UserRole;
import authroles.authroles.security.JwtUtil;
import authroles.authroles.service.MyUserDetailsService;
import authroles.authroles.service.MyUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthenticationController {
    private final AuthenticationManager authaManager;
    private final JwtUtil jwtUtil;
    private final MyUserDetailsService myUserDetailsService;
    private final MyUserService myUserService;

    @PostMapping("/signin")
    public ResponseEntity<String> signin(@RequestBody MyUser request) {
        Authentication auth = authaManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        String jwt = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(jwt);
    }

    @PostMapping("/signup")
    public ResponseEntity<MyUser> signup(@RequestBody MyUser request,@RequestParam Set<UserRole> roles) {

        MyUser saved = myUserService.save(request, roles);
        return ResponseEntity.ok(saved);
    }
}
