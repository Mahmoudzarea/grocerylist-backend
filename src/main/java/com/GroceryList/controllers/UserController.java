package com.GroceryList.controllers;


import com.GroceryList.entities.GroceryItem;
import com.GroceryList.entities.ShoppingList;
import com.GroceryList.entities.User;
import com.GroceryList.repositories.GroceryItemRepository;
import com.GroceryList.repositories.ShoppingListItemRepository;
import com.GroceryList.repositories.ShoppingListRepository;

import com.GroceryList.repositories.UserRepository;

import com.GroceryList.services.TheMealDbService;
import org.springframework.web.bind.annotation.*;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user/items")
public class UserController {

    private final ShoppingListItemRepository shoppingListItemRepository;
    private final ShoppingListRepository shoppingListRepository;
    private final GroceryItemRepository groceryItemRepository;

    public UserController(ShoppingListItemRepository shoppingListItemRepository,
                          ShoppingListRepository shoppingListRepository,
                          GroceryItemRepository groceryItemRepository
                          ) {
        this.shoppingListItemRepository = shoppingListItemRepository;
        this.shoppingListRepository = shoppingListRepository;
        this.groceryItemRepository = groceryItemRepository;

    }

    @GetMapping("/list")
    public List<GroceryItem> getItems(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category
    ) {
        boolean hasName = name != null && !name.trim().isEmpty();
        boolean hasCategory = category != null && !category.trim().isEmpty();

        if (!hasName && !hasCategory) {
            return groceryItemRepository.findAll();
        }
        if (hasName && hasCategory) {
            return groceryItemRepository
                    .findByNameAndCategory(name.trim(), category.trim());
        }
        if (hasName) {
            return groceryItemRepository.findByName(name.trim());
        }
        return groceryItemRepository.findByCategory(category.trim());
    }




    @GetMapping("/{id}")
    public Optional<GroceryItem> getItemById(@PathVariable Long id)
    {
        return groceryItemRepository.findById(id);
    }



}
