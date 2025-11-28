package ru.gl.ms_cs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.gl.ms_cs.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UserRep extends JpaRepository<User, Long> {

    List<User> findAllByIdIn(Set<Long> ids);

    Optional<User> findByLogin(String login);

    boolean existsByLogin(String login);

    boolean existsByLoginAndIdNot(String login, Long id);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsById(Long id);
}
