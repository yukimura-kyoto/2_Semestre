package com.senai.HelpPet.repository;

import com.senai.HelpPet.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
}
