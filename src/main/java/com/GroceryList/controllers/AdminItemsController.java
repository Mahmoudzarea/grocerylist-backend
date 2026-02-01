package com.GroceryList.controllers;

import com.GroceryList.dto.ExternalMealDto;
import com.GroceryList.entities.GroceryItem;
import com.GroceryList.repositories.GroceryItemRepository;
import com.GroceryList.services.TheMealDbService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/admin/items")
public class AdminItemsController {

    private final TheMealDbService theMealDbService;
    private final GroceryItemRepository groceryItemRepository;

    public AdminItemsController(TheMealDbService theMealDbService,
                                GroceryItemRepository groceryItemRepository) {
        this.theMealDbService = theMealDbService;
        this.groceryItemRepository = groceryItemRepository;
    }

    //  Search external API
    @GetMapping("/search")
    public List<ExternalMealDto> search(@RequestParam String q) {
        return theMealDbService.searchMeals(q);
    }

    //  Approve one item (save to DB)
    @PostMapping("/approve")
    public GroceryItem approve(@RequestBody ApproveItemRequest req) {

        if (groceryItemRepository.existsByExternalId(req.externalId())) {
            throw new RuntimeException("Item already approved");
        }

        GroceryItem item = new GroceryItem();
//        if (req.externalId() == null || req.externalId().isBlank()) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "externalId is required");
//        }
        item.setExternalId(req.externalId());
        item.setName(req.name());
        item.setCategory(req.category());
        item.setBrand(req.brand());
        item.setCalories(req.calories() == null ? null : req.calories().doubleValue());
        if (req.estimatedPrice() != null) {
            item.setEstimatedPrice(BigDecimal.valueOf(req.estimatedPrice()));
        } else {
            item.setEstimatedPrice(BigDecimal.ZERO); // or null if your DB allows
        }

        item.setNutrientsJson(req.nutrientsJson());

        return groceryItemRepository.save(item);
    }

    //  Remove approved item
    @DeleteMapping("/{id}")
    public void deleteApproved(@PathVariable Long id) {
        groceryItemRepository.deleteById(id);
    }

    //  List approved items (admin view)
    @GetMapping("/approved")
    public List<GroceryItem> listApproved() {
        return groceryItemRepository.findAll();
    }

    public record ApproveItemRequest(
            String externalId,
            String name,
            String category,
            String brand,
            Integer calories,
            Double estimatedPrice,
            String nutrientsJson
    ) {}
}



