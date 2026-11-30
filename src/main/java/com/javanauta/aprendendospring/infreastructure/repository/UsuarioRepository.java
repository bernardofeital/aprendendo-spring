package com.javanauta.aprendendospring.infreastructure.repository;

import com.javanauta.aprendendospring.infreastructure.entity.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario, Long> {

    boolean existsByEmail (String email);

    Optional<Usuario> findByEmail (String email);

    List<Usuario> email(String email);

    @Transactional
    void deleteByEmail(String email);
}
