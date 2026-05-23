package com.giorgias18.cardvault.model; // package per organizzare le classi del progetto

import jakarta.persistence.Entity;
import jakarta.persistence.Table; 
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Entity // indica che questa classe è un'entità JPA, mappata a una tabella del database
@Table(name = "users") // specifica il nome della tabella nel database
@Getter // genera tutti i getter
@Setter // genera tutti i setter
@NoArgsConstructor // genera un costruttore senza argomenti
@AllArgsConstructor // genera un costruttore con tutti gli argomenti


public class User {
    
    @Id // indica che questo campo è la chiave primaria della tabella
    @GeneratedValue(strategy = GenerationType.IDENTITY) // specifica che l'id è generato automaticamente dal database

    private long id;
    private String username;
    private String email;
    private String passwordHash;
}
