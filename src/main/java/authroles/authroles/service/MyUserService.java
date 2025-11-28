package authroles.authroles.service;

import authroles.authroles.entities.MyUser;
import authroles.authroles.entities.UserRole;
import authroles.authroles.repositories.MyUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@AllArgsConstructor
public class MyUserService {
    private final MyUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public MyUser save(MyUser user, Set<UserRole> roles){

        if (repository.existsByUsernameOrEmail(user.getUsername(),user.getEmail())){
            throw new RuntimeException("Username or Email already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(roles);
        return repository.save(user);
    }





}
