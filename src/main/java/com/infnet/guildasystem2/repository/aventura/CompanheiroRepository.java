package com.infnet.guildasystem2.repository.aventura;

import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.model.aventura.Companheiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanheiroRepository extends JpaRepository<Companheiro, Aventureiro> {

    Optional<Companheiro> findByAventureiro(Aventureiro aventureiro);

    boolean existsByAventureiro(Aventureiro aventureiro);
}