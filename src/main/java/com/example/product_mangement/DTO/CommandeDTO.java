package com.example.product_mangement.DTO;

import java.util.List;

public class CommandeDTO {
    private Integer clientId;
    private List<ProduitQuantite> produits;

    public CommandeDTO() {}

    public CommandeDTO(Integer clientId, List<ProduitQuantite> produits) {
        this.clientId = clientId;
        this.produits = produits;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public List<ProduitQuantite> getProduits() {
        return produits;
    }

    public void setProduits(List<ProduitQuantite> produits) {
        this.produits = produits;
    }
}

