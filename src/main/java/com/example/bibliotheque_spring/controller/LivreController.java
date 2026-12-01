package com.example.bibliotheque_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.bibliotheque_spring.DTO.LivreCreateDTO;
import com.example.bibliotheque_spring.DTO.LivreUpdateDTO;
import com.example.bibliotheque_spring.entity.Livre;
import com.example.bibliotheque_spring.service.LivreService;
import org.springframework.http.ResponseEntity;



@RestController
@RequestMapping("/api/livres")
public class LivreController {
    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping("/disponibles")
    public List<Livre> getAvailableLivres() {
        return livreService.getDisponibleLivres();
    }

    @GetMapping
    public List<Livre> getAllLivres() {
        return livreService.getAllLivres();
    }

    @PostMapping
    public Livre createLivre(@RequestBody LivreCreateDTO livreDTO) {
        return livreService.createLivre(livreDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteLivre(@PathVariable Long id) {
        livreService.deleteLivre(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livre> updateLivre(@PathVariable Long id, @RequestBody LivreUpdateDTO livreDTO) {
        try {
            Livre updatedLivre = livreService.updateLivre(id, livreDTO);
            return ResponseEntity.ok(updatedLivre);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}