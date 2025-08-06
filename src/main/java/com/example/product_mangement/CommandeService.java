package com.example.product_mangement;

import com.example.product_mangement.DTO.CommandeDTO;
import com.example.product_mangement.DTO.ProduitQuantite;
import com.example.product_mangement.model.Commandes;
import com.example.product_mangement.model.LigneCommande;
import com.example.product_mangement.model.Product;
import com.example.product_mangement.repository.ClientRepository;
import com.example.product_mangement.repository.CommandeRepository;
import com.example.product_mangement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ClientRepository clientRepository;

    public Commandes passerCommande(CommandeDTO dto) {
        Commandes commande = new Commandes();
        commande.setDateCommande(LocalDate.now());
        commande.setStatut("en cours");
        commande.setClient(clientRepository.findById(dto.getClientId()).orElseThrow());

        double total = 0;
        List<LigneCommande> lignes = new ArrayList<>();

        for (ProduitQuantite item : dto.getProduits()) {
            Product produit = productRepository.findById(item.getId()).orElseThrow();

            if (produit.getQuantity() < item.getQuantite()) {
                throw new RuntimeException("Stock insuffisant pour le produit " + produit.getNom());
            }

            produit.setQuantity(produit.getQuantity() - item.getQuantite());
            productRepository.save(produit); // il faut sauvegarder la nouvelle quantité

            LigneCommande ligne = new LigneCommande();
            ligne.setProduit(produit);
            ligne.setQuantite(item.getQuantite());
            ligne.setPrixUnitaire(produit.getPrix());
            ligne.setCommande(commande);
            lignes.add(ligne);

            total += produit.getPrix() * item.getQuantite();
        }

        commande.setTotal(total);
        commande.setLignesCommande(lignes);

        return commandeRepository.save(commande);
    }
    public List<Commandes> getCommandesByClientId(Integer clientId) {
        return commandeRepository.findByClientId(clientId);
    }

}

