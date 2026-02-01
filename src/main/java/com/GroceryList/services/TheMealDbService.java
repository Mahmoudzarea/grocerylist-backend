package com.GroceryList.services;

import com.GroceryList.dto.ExternalMealDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class TheMealDbService {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<ExternalMealDto> searchMeals(String keyword) {
        String url = "https://www.themealdb.com/api/json/v1/1/search.php?s=" + keyword;

        Map<?, ?> response = restTemplate.getForObject(url, Map.class);
        Object mealsObj = response.get("meals");
        if (mealsObj == null) return List.of();

        List<Map<String, Object>> meals = (List<Map<String, Object>>) mealsObj;

        return meals.stream()
                .map(m -> new ExternalMealDto(
                        String.valueOf(m.get("idMeal")),        // externalId
                        String.valueOf(m.get("strMeal")),       // name
                        String.valueOf(m.get("strCategory")),   // category
                        null,                                   // brand
                        null,                                   // calories
                        null,                                   // estimatedPrice
                        null                                    // nutrientsJson
                ))
                .toList();
    }
}
