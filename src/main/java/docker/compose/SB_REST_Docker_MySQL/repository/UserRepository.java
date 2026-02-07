package docker.compose.SB_REST_Docker_MySQL.repository;

import docker.compose.SB_REST_Docker_MySQL.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
