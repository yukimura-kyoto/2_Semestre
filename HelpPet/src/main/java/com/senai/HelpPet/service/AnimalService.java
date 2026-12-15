package com.senai.HelpPet.service;

import com.senai.HelpPet.model.Animal;
import com.senai.HelpPet.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    @Autowired
    AnimalRepository animalRepository;

    public List<Animal> mostrarAnimal(){
        List<Animal> pets = animalRepository.findAll();
        return pets;
    }

    public Animal criarAnimal(Animal a){
        Animal animal = new Animal(a);
        return  animalRepository.save(animal);
    }

}
