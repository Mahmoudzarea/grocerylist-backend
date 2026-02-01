package com.GroceryList.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
@Setter
@Getter
@Entity
@Table(name = "grocery_items",
        indexes = {
                @Index(name = "idx_grocery_name", columnList = "name"),
                @Index(name = "idx_grocery_category", columnList = "category")
        },
        uniqueConstraints = @UniqueConstraint(name = "uq_source_external", columnNames = {"source", "external_id"})
)
public class GroceryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id", nullable = false, length = 80)
    private String externalId;

    @Column(nullable = false, length = 50)
    private String source = "THEMEALDB"; // e.g. TheMealDB

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 120)
    private String category;

    @Column(length = 120)
    private String brand;

    @Column(name = "estimated_price", precision = 10, scale = 2)
    private BigDecimal estimatedPrice;

    private Double calories;

    @Column(name = "nutrients_json", columnDefinition = "json")
    private String nutrientsJson; // store JSON string

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(nullable = false)
    private boolean approved = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by")
    private User addedBy;

    @Column(name = "added_at", nullable = false)
    private Instant addedAt = Instant.now();

    public GroceryItem() {}

    public Long getId() { return id; }

    public String getExternalId() { return externalId; }
    public void setExternalId(String externalId) { this.externalId = externalId; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public BigDecimal getEstimatedPrice() { return estimatedPrice; }
    public void setEstimatedPrice(BigDecimal estimatedPrice) { this.estimatedPrice = estimatedPrice; }

    public Double getCalories() { return calories; }
    public void setCalories(Double calories) { this.calories = calories; }

    public String getNutrientsJson() { return nutrientsJson; }
    public void setNutrientsJson(String nutrientsJson) { this.nutrientsJson = nutrientsJson; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public User getAddedBy() { return addedBy; }
    public void setAddedBy(User addedBy) { this.addedBy = addedBy; }

    public Instant getAddedAt() { return addedAt; }
    public void setAddedAt(Instant addedAt) { this.addedAt = addedAt; }
}
