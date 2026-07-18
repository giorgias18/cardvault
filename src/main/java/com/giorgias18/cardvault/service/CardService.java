package com.giorgias18.cardvault.service;

import com.giorgias18.cardvault.model.Card;
import com.giorgias18.cardvault.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service // indica che questa classe è un servizio Spring, che contiene la logica di business dell'applicazione
@RequiredArgsConstructor // genera un costruttore con tutti i campi final, utile per l'iniezione delle dipendenze
public class CardService {

    private final CardRepository cardRepository;

    public List<Card> getAllCards() { // restituisce una lista di tutte le Card presenti nel database
        return cardRepository.findAll();
    }
    public Optional<Card> getCardById(Long id) { // restituisce un oggetto Optional che può contenere una Card o essere vuoto se non esiste una Card con l'id specificato
        return cardRepository.findById(id);
    }
    public Card saveCard(Card card) {
        return cardRepository.save(card); // salva una nuova Card nel database e restituisce l'oggetto salvato
    }

    public void deleteCard(Long id) {
        cardRepository.deleteById(id); // elimina la Card con l'id specificato dal database
    }
}



