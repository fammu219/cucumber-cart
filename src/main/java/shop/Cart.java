package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    public static final int MAX_PER_ITEM = 10;

    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0);

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode = null;

    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }
        int newQuantity = items.getOrDefault(item, 0) + quantity;
        if (newQuantity > MAX_PER_ITEM) {
            throw new IllegalArgumentException("Maximum 10 of any one item");
        }
        items.put(item, newQuantity);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void applyDiscountCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = code;
    }

    public double subtotal() {
        double sum = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            sum += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return round(sum);
    }

    public double discountedSubtotal() {
        double sub = subtotal();
        if ("SAVE10".equals(discountCode)) {
            return round(sub * 0.90);
        }
        if ("SAVE20".equals(discountCode) && sub >= 100) {
            return round(sub * 0.80);
        }
        return sub;
    }

    public double shipping() {
        if (items.isEmpty()) {
            return 0;
        }
        return discountedSubtotal() >= 50 ? 0 : 5;
    }

    public double total() {
        return round(discountedSubtotal() + shipping());
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}