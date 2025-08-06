package com.example.product_mangement.repository;

import com.example.product_mangement.model.Commandes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commandes, Integer> {
    List<Commandes> findByClientId(Integer clientId);

}
