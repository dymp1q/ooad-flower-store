package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;

/** What a customer is looking for. A null field means "any". */
public record FlowerSpec(FlowerType type, FlowerColor color, Double maxPrice) {

    public boolean matches(Flower flower) {
        if (flower == null) {
            return false;
        }
        boolean typeMatches = type == null || type == flower.getFlowerType();
        boolean colorMatches = color == null || color == flower.getFlowerColor();
        boolean priceMatches = maxPrice == null || flower.getPrice() <= maxPrice;
        return typeMatches && colorMatches && priceMatches;
    }
}
