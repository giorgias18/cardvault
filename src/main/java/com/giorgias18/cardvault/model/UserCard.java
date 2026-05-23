package com.giorgias18.cardvault.model; // package per organizzare le classi del progetto

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table; 
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Entity // indica che questa classe è un'entità JPA, mappata a una tabella del database
@Table(name = "user_cards") // specifica il nome della tabella nel database
@Getter // genera tutti i getter
@Setter // genera tutti i setter
@NoArgsConstructor // genera un costruttore senza argomenti
@AllArgsConstructor // genera un costruttore con tutti gli argomenti


public class UserCard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user; // Riferimento all'utente che possiede la carta
   
    @ManyToOne
    private Card card; // Riferimento alla carta specifica

    private Integer quantity; // Utilizza Integer per consentire il valore null
    
    @Column(name = "card_condition")
    private String condition; // Condizione della carta (es. "Mint", "Near Mint", "Good", ecc.)
    private String notes; // Note aggiuntive sulla carta (es. "Autografata", "Edizione limitata", ecc.)
}
