package pl.edu.upsanok.bezpieczenstwo.v1.logging;

import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
@Profile("v1")
public interface UserVersionOneRepository extends JpaRepository<UsersVersionOneEntity, Integer> {
  @Query(nativeQuery = true, value = "SELECT * FROM users_v1 WHERE user_login = :username ")
  List<UsersVersionOneEntity> findByUsername(String username);
}
