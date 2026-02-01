package com.GroceryList.dto;

public record ExternalMealDto(
        String externalId,
        String name,
        String category,
        String brand,
        Integer calories,
        Double estimatedPrice,
        String nutrientsJson
) {}
