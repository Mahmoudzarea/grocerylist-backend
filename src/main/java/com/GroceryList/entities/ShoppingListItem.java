package com.GroceryList.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "shopping_list_items",
        uniqueConstraints = @UniqueConstraint(name = "uq_list_item", columnNames = {"shopping_list_id", "grocery_item_id"}))
public class ShoppingListItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "shopping_list_id", nullable = false)
    private ShoppingList shoppingList;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "grocery_item_id", nullable = false)
    private GroceryItem groceryItem;

    @Column(nullable = false)
    private int quantity = 1;

    public ShoppingListItem() {}

    public Long getId() { return id; }

    public ShoppingList getShoppingList() { return shoppingList; }
    public void setShoppingList(ShoppingList shoppingList) { this.shoppingList = shoppingList; }

    public GroceryItem getGroceryItem() { return groceryItem; }
    public void setGroceryItem(GroceryItem groceryItem) { this.groceryItem = groceryItem; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
