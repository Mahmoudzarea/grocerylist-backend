package com.GroceryList.repositories;

import com.GroceryList.entities.ShoppingListItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShoppingListItemRepository extends JpaRepository<ShoppingListItem, Long> {
    List<ShoppingListItem> findByShoppingListId(Long shoppingListId);
    Optional<ShoppingListItem> findByShoppingListIdAndGroceryItemId(Long shoppingListId, Long groceryItemId);
}
