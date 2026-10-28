package com.senai.HelpPet.controller;

import com.senai.HelpPet.model.Animal;
import com.senai.HelpPet.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animais")   // ✅ /api no path
public class AnimalController {

    @Autowired
    AnimalService animalService;

    @GetMapping
    public List<Animal> mostrarAnimal() {
        return animalService.mostrarAnimal();
    }

    @PostMapping
    public Animal criarAnimal(@RequestBody Animal pet) {   // ✅ lê o JSON
        return animalService.criarAnimal(pet);
    }
}