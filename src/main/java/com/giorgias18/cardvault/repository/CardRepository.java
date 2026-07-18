package com.giorgias18.cardvault.repository;

import com.giorgias18.cardvault.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // indica che questa interfaccia è un repository Spring Data JPA, che fornisce metodi per l'accesso ai dati
public interface CardRepository extends JpaRepository<Card, Long> {
}