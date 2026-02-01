package com.GroceryList.repositories;

import com.GroceryList.entities.GroceryItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> {
    Optional<GroceryItem> findByExternalId(String externalId);
    boolean existsByExternalId(String externalId);
    List<GroceryItem> findByName(String name);
    List<GroceryItem> findByCategory(String category);
    List<GroceryItem> findByNameAndCategory(String name, String category);


}
