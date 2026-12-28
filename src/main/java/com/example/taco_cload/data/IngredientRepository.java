package com.example.taco_cload.data;

import com.example.taco_cload.Ingredient;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface IngredientRepository extends CrudRepository<Ingredient, String> {
    Iterable<Ingredient> findAll();

    Ingredient save(Ingredient ingredient);

    Optional<Ingredient> findById(String id);
}
