package authroles.authroles.service;

import authroles.authroles.repositories.MyUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MyUserDetailsService implements UserDetailsService {
    private final MyUserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
        return repository.findByUsername(usernameOrEmail)
                .orElseGet(()->repository.findByEmail(usernameOrEmail)
                .orElseThrow(()->new UsernameNotFoundException
                        ("User not found with username or email: "+usernameOrEmail)));

    }
}
