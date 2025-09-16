package dev.thangngo.travelsoftdream.repositories;

import dev.thangngo.travelsoftdream.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> getUserById(UUID id);
    void deleteById(UUID id);
}
