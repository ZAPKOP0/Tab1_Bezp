package pl.edu.upsanok.bezpieczenstwo.v1.logging;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.edu.upsanok.bezpieczenstwo.UserCredentialsService;
import pl.edu.upsanok.bezpieczenstwo.v2.logging.UsersVersionTwoEntity;

@AllArgsConstructor
@Service
@Profile("v1")
public class UsersCredentialService implements UserDetailsService, UserCredentialsService<UsersVersionOneEntity> {

  private final UserVersionOneRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return userRepository.findByUsername(username).stream()
        .findFirst()
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Override
  public UsersVersionOneEntity register(String username, String password) {
    UsersVersionOneEntity savedEntity = userRepository.save(
        UsersVersionOneEntity.builder()
            .userLogin(username)
            .userPassword(password)
            .build());
    return savedEntity;
  }
}
