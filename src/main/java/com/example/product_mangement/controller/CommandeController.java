package com.example.product_mangement.controller;

import com.example.product_mangement.CommandeService;
import com.example.product_mangement.DTO.CommandeDTO;
import com.example.product_mangement.model.Commandes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    @PostMapping("/passerCommande")
    public ResponseEntity<Commandes> passerCommande(@RequestBody CommandeDTO dto) {
        Commandes nouvelleCommande = commandeService.passerCommande(dto);
        return ResponseEntity.ok(nouvelleCommande);
    }
    @GetMapping("/commandes/client/{clientId}")
    public ResponseEntity<List<Commandes>> getCommandesByClientId(@PathVariable Integer clientId) {
        List<Commandes> commandes = commandeService.getCommandesByClientId(clientId);

        if (commandes.isEmpty()) {
            return ResponseEntity.noContent().build(); // ou notFound() si souhaité
        }

        return ResponseEntity.ok(commandes);
    }




}

