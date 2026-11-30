package com.javanauta.aprendendospring.infreastructure.repository;

import com.javanauta.aprendendospring.infreastructure.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository <Endereco, Long> {
}
