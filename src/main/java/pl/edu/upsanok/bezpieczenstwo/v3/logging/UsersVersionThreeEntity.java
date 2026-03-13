package pl.edu.upsanok.bezpieczenstwo.v3.logging;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "users_v3")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Profile("v3")
public class UsersVersionThreeEntity implements UserDetails {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "user_login", nullable = false, length = 255)
  private String userLogin;

  @Column(name = "user_password", nullable = false, length = 255)
  private String userPassword;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return List.of();
  }

  @Override
  public @Nullable String getPassword() {
    return userPassword;
  }

  @Override
  public String getUsername() {
    return userLogin;
  }
}
