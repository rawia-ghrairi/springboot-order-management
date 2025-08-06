package com.example.product_mangement.controller;

import com.example.product_mangement.model.Client;
import com.example.product_mangement.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClientController{
    @Autowired
    ClientRepository clientRepository;

    @GetMapping("/clients")
    public List<Client> getAllProduct(){
        return clientRepository.findAll();
    }

    @PostMapping("/newClient")
    public Client addClient(@RequestBody Client client){
        return clientRepository.save(client);
    }

    @DeleteMapping("/deleteClient/{id}")
    public String  deleteClient(@PathVariable Integer id){
        clientRepository.deleteById(id);
        return "Delete with success";
    }

    @PutMapping("/updateClient/{id}")
    public Client  deleteProduct(@PathVariable Integer id, @RequestBody Client client2){
        Client client=clientRepository.getOne(id);
        client.setNom(client2.getNom());
        client.setPhone(client2.getPhone());
        client.setAddress(client2.getAddress());
        client.setEmail(client2.getEmail());
        return clientRepository.save(client);
    }



}
