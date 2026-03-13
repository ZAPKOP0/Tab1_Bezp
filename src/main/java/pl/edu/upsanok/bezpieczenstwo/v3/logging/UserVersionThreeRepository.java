package pl.edu.upsanok.bezpieczenstwo.v3.logging;

import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pl.edu.upsanok.bezpieczenstwo.v1.logging.UsersVersionOneEntity;
import pl.edu.upsanok.bezpieczenstwo.v2.logging.UsersVersionTwoEntity;

@Repository
@Profile("v3")
public interface UserVersionThreeRepository extends JpaRepository<UsersVersionThreeEntity, Integer> {
  @Query(nativeQuery = true, value = "SELECT * FROM users_v3 WHERE user_login = :username ")
  List<UsersVersionThreeEntity> findByUsername(String username);
}
