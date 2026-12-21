package com.example.taco_cload.data;

import com.example.taco_cload.Ingredient;

import java.util.Optional;

public interface IngredientRepository {
    Iterable<Ingredient> findAll();

    Ingredient save(Ingredient ingredient);

    Optional<Ingredient> findById(String id);
}
