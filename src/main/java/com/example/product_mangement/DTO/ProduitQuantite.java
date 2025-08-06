package com.example.product_mangement.DTO;

public class ProduitQuantite {
    private Integer id;
    private Integer quantity;

    public ProduitQuantite() {}

    public ProduitQuantite(Integer id, Integer quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setProduitId(Integer id) {
        this.id = id;
    }

    public Integer getQuantite() {
        return quantity;
    }

    public void setQuantite(Integer quantity) {
        this.quantity = quantity;
    }
}

