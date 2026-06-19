class FoodItem {
    private String name;
    private double price;
    
    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void displayMenuItem() {
        System.out.println(name + " - $" + price);
    }
}
class Pizza extends FoodItem {
    private String size;
    private String[] toppings;
    
    public Pizza(String name, double price, String size, String[] toppings) {
        super(name, price);
        this.size = size;
        this.toppings = toppings;
    }
    
    @Override
    public void displayMenuItem() {
        System.out.println(" PIZZA: " + getName());
        System.out.println("   Size: " + size);
        System.out.println("   Price: $" + getPrice());
        System.out.print("   Toppings: ");
        for (String topping : toppings) {
            System.out.print(topping + " ");
        }
        System.out.println();
    }
}

class Burger extends FoodItem {
    private boolean hasCheese;
    private String pattyType;
    
    public Burger(String name, double price, boolean hasCheese, String pattyType) {
        super(name, price);
        this.hasCheese = hasCheese;
        this.pattyType = pattyType;
    }
    
    @Override
    public void displayMenuItem() {
        System.out.println(" BURGER: " + getName());
        System.out.println("   Patty: " + pattyType);
        System.out.println("   Cheese: " + (hasCheese ? "Yes" : "No"));
        System.out.println("   Price: $" + getPrice());
    }
}

class Salad extends FoodItem {
    private String[] ingredients;
    
    public Salad(String name, double price, String[] ingredients) {
        super(name, price);
        this.ingredients = ingredients;
    }
    
    @Override
    public void displayMenuItem() {
        System.out.println(" SALAD: " + getName());
        System.out.print("   Ingredients: ");
        for (String ingredient : ingredients) {
            System.out.print(ingredient + " ");
        }
        System.out.println();
        System.out.println("   Price: $" + getPrice());
    }
}

public class FoodOrderApp {
    public static void main(String[] args) {
        FoodItem[] menu = {
            new Pizza("Margherita", 12.99, "Large", new String[]{"Mozzarella", "Tomato", "Basil"}),
            new Burger("Classic Burger", 8.99, true, "Beef"),
            new Salad("Caesar Salad", 7.99, new String[]{"Lettuce", "Parmesan", "Croutons", "Dressing"})
        };
        
        System.out.println("🍽️ Food Ordering App - Menu 🍽️\n");
        for (FoodItem item : menu) {
            item.displayMenuItem();
            System.out.println();
        }
        
        double total = 0;
        for (FoodItem item : menu) {
            total += item.getPrice();
        }
        System.out.println("Total Menu Price: $" + total);
    }
}