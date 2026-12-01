package com.example.bibliotheque_spring.controller;
import com.example.bibliotheque_spring.DTO.*;

import java.util.List;
import com.example.bibliotheque_spring.entity.*;
import com.example.bibliotheque_spring.service.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {
    private final AuteurService auteurService;
    
        public AuteurController(AuteurService auteurService) {
            this.auteurService = auteurService;
        }
    
        @GetMapping
        public List<Auteur> getAllAuteurs() {
            return auteurService.getAllAuteurs();
        }
    
        @PostMapping
        public Auteur createAuteur(@RequestBody AuteurCreateDTO auteurDTO) {
            return auteurService.createAuteur(auteurDTO);
        }
    
        @PutMapping("/{id}")
        public Auteur updateAuteur(@PathVariable Long id, @RequestBody AuteurUpdateDTO auteurDTO) {
            return auteurService.updateAuteur(id, auteurDTO);
        }
    
        @DeleteMapping("/{id}")
        public void deleteAuteur(@PathVariable Long id) {
            auteurService.deleteAuteur(id);
        }
    
}
