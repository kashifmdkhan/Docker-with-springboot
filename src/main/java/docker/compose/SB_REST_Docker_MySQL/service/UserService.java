package docker.compose.SB_REST_Docker_MySQL.service;

import docker.compose.SB_REST_Docker_MySQL.entity.User;
import docker.compose.SB_REST_Docker_MySQL.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User fetchUser(Integer id){
        return userRepository.findById(id).orElse(null);
    }

    public User saveUser(User user){
        return userRepository.save(user);
    }
}
