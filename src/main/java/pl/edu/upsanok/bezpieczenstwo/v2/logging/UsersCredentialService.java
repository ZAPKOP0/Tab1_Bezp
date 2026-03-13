package pl.edu.upsanok.bezpieczenstwo.v2.logging;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.edu.upsanok.bezpieczenstwo.UserCredentialsService;
import pl.edu.upsanok.bezpieczenstwo.v1.logging.UserVersionOneRepository;
import pl.edu.upsanok.bezpieczenstwo.v1.logging.UsersVersionOneEntity;

@AllArgsConstructor
@Service
@Profile({"v2"})
public class UsersCredentialService implements UserDetailsService, UserCredentialsService<UsersVersionTwoEntity> {

  private final UserVersionTwoRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return userRepository.findByUsername(username).stream()
        .findFirst()
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Override
  public UsersVersionTwoEntity register(String username, String password) {
    String hashedPassword = passwordEncoder.encode(password);
    UsersVersionTwoEntity savedEntity = userRepository.save(
        UsersVersionTwoEntity.builder()
            .userLogin(username)
            .userPassword(hashedPassword)
            .build());
    return savedEntity;
  }
}
