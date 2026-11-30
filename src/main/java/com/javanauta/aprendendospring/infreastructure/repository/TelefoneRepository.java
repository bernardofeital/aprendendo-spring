package com.javanauta.aprendendospring.infreastructure.repository;

import com.javanauta.aprendendospring.infreastructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository <Telefone, Long> {
}
