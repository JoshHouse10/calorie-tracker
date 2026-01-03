package com.mealPlanner.app.dto;

import com.mealPlanner.app.entity.Item;
import com.mealPlanner.app.enums.IngredientType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class ItemDto extends EntityDto {


    private String name;
    private IngredientType type;
    private String brand;
    private Integer caloriesPer100g;
    private Double proteinPer100g;
    private Double carbsPer100g;
    private Double fatPer100g;
    private String barcode;

    public ItemDto(Item item) {
        this.id = item.getId();
        this.name = item.getName();
        this.brand = item.getBrand();
        this.caloriesPer100g = item.getCaloriesPer100g();
        this.proteinPer100g = item.getProteinPer100g();
        this.carbsPer100g = item.getCarbsPer100g();
        this.fatPer100g = item.getFatPer100g();
        this.barcode = item.getBarcode();
    }

    public ItemDto() {
    }

    public String getName() {
        return name;
    }

    public IngredientType getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public Integer getCaloriesPer100g() {
        return caloriesPer100g;
    }

    public Double getProteinPer100g() {
        return proteinPer100g;
    }

    public Double getCarbsPer100g() {
        return carbsPer100g;
    }

    public Double getFatPer100g() {
        return fatPer100g;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(IngredientType type) {
        this.type = type;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCaloriesPer100g(Integer caloriesPer100g) {
        this.caloriesPer100g = caloriesPer100g;
    }

    public void setProteinPer100g(Double proteinPer100g) {
        this.proteinPer100g = proteinPer100g;
    }

    public void setCarbsPer100g(Double carbsPer100g) {
        this.carbsPer100g = carbsPer100g;
    }

    public void setFatPer100g(Double fatPer100g) {
        this.fatPer100g = fatPer100g;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }
}
