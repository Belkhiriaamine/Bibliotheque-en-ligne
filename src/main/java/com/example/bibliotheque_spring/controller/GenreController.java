package com.example.bibliotheque_spring.controller;
import com.example.bibliotheque_spring.DTO.*;

import java.util.List;
import com.example.bibliotheque_spring.entity.*;
import com.example.bibliotheque_spring.service.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreService genreService;
    
        public GenreController(GenreService genreService) {
            this.genreService = genreService;
        }
    
        @GetMapping
        public List<Genre> getAllGenres() {
            return genreService.getAllGenres();
        }
    
        @PostMapping
        public Genre createGenre(@RequestBody GenreCreateDTO genreDTO) {
            return genreService.createGenre(genreDTO);
        }
    
        @PutMapping("/{id}")
        public Genre updateGenre(@PathVariable Long id, @RequestBody GenreUpdateDTO genreDTO) {
            return genreService.updateGenre(id, genreDTO);
        }
    
        @DeleteMapping("/{id}")
        public void deleteGenre(@PathVariable Long id) {
            genreService.deleteGenre(id);
        }
    
}
