package pl.edu.upsanok.bezpieczenstwo;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.edu.upsanok.bezpieczenstwo.v1.logging.UsersVersionOneEntity;

@Service
public interface UserCredentialsService<T> {
  UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;

  T register(String username, String password);
}
