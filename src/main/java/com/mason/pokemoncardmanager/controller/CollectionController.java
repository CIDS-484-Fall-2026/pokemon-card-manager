package com.mason.pokemoncardmanager.controller;

import com.mason.pokemoncardmanager.model.PokemonCard;
import com.mason.pokemoncardmanager.repository.PokemonCardRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class CollectionController {

    private final PokemonCardRepository cardRepository;

    // Connects the controller to the repository for accessing saved cards.
    public CollectionController(PokemonCardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    // Retrieves saved cards and displays them on the collection webpage.
    @GetMapping("/collection")
    public String showCollection(Model model) {
        model.addAttribute("cards", cardRepository.findAll());
        return "collection";
    }

    // Displays the form for adding a new Pokemon card.
    @GetMapping("/collection/add")
    public String showAddCardForm() {
        return "add-card";
    }

    // Saves the submitted card to Oracle and returns to the collection.
    @PostMapping("/collection/add")
    public String addCard(@ModelAttribute PokemonCard card) {
        card.setId(null);
        cardRepository.save(card);
        return "redirect:/collection";
    }

    // Retrieves a saved card and displays its information in the edit form.
    @GetMapping("/collection/edit/{id}")
    public String showEditCardForm(@PathVariable Long id, Model model) {
        PokemonCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Card not found"));

        model.addAttribute("card", card);
        return "edit-card";
    }

    // Updates an existing card in Oracle and returns to the collection.
    @PostMapping("/collection/edit/{id}")
    public String updateCard(@PathVariable Long id,
                             @ModelAttribute PokemonCard updatedCard) {

        PokemonCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Card not found"));

        card.setName(updatedCard.getName());
        card.setSetName(updatedCard.getSetName());
        card.setCardNumber(updatedCard.getCardNumber());
        card.setRarity(updatedCard.getRarity());
        card.setImageUrl(updatedCard.getImageUrl());
        card.setQuantity(updatedCard.getQuantity());

        cardRepository.save(card);
        return "redirect:/collection";
    }

    // Deletes a saved card from Oracle and returns to the collection.
    @PostMapping("/collection/delete/{id}")
    public String deleteCard(@PathVariable Long id) {
        PokemonCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Card not found"));

        cardRepository.delete(card);
        return "redirect:/collection";
    }
}