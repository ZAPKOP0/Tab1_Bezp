package pl.edu.upsanok.bezpieczenstwo.v3.logging;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pl.edu.upsanok.bezpieczenstwo.UserCredentialsService;
import pl.edu.upsanok.bezpieczenstwo.v2.logging.UserVersionTwoRepository;
import pl.edu.upsanok.bezpieczenstwo.v2.logging.UsersVersionTwoEntity;

@AllArgsConstructor
@Service
@Profile({"v3"})
public class UsersCredentialService implements UserDetailsService, UserCredentialsService<UsersVersionThreeEntity> {

  private final UserVersionThreeRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return userRepository.findByUsername(username).stream()
        .findFirst()
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Override
  public UsersVersionThreeEntity register(String username, String password) {
    String hashedPassword = passwordEncoder.encode(password);
    UsersVersionThreeEntity savedEntity = userRepository.save(
        UsersVersionThreeEntity.builder()
            .userLogin(username)
            .userPassword(hashedPassword)
            .build());
    return savedEntity;
  }
}
