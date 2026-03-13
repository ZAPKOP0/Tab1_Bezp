package pl.edu.upsanok.bezpieczenstwo.v2.logging;

import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
@Profile("v2")
public interface UserVersionTwoRepository extends JpaRepository<UsersVersionTwoEntity, Integer> {
  @Query(nativeQuery = true, value = "SELECT * FROM users_v2 WHERE user_login = :username ")
  List<UsersVersionTwoEntity> findByUsername(String username);
}
