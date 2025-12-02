package com.example.voiture.service_voiture.entities;

import ch.qos.logback.core.net.server.Client;
import jakarta.persistence.*;

@Entity
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricule;
    private String marque;
    private String model;

    // Version simple avec idClient
    private Long idClient;

    // Si tu veux exposer le client complet (optionnel)
    @Transient
    private Client client;

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Long getIdClient() { return idClient; }
    public void setIdClient(Long idClient) { this.idClient = idClient; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
