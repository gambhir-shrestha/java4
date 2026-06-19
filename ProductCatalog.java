class Product {
    protected String name;
    protected double price;
    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    public void displayDetails() {
        System.out.println("Product: " + name);
        System.out.println("Price: $" + price);
    }
}

class Electronics extends Product {
    private int warrantyPeriod; // in months
    
    public Electronics(String name, double price, int warrantyPeriod) {
        super(name, price);
        this.warrantyPeriod = warrantyPeriod;
    }
    
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Category: Electronics");
        System.out.println("Warranty: " + warrantyPeriod + " months");
    }
}

class Clothing extends Product {
    private String size;
    private String material;
    
    public Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }
    
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Category: Clothing");
        System.out.println("Size: " + size);
        System.out.println("Material: " + material);
    }
}

class Grocery extends Product {
    private String expiryDate;
    
    public Grocery(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }
    
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Category: Grocery");
        System.out.println("Expiry Date: " + expiryDate);
    }
}

public class ProductCatalog {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics("Laptop", 999.99, 24),
            new Clothing("T-Shirt", 29.99, "M", "Cotton"),
            new Grocery("Milk", 3.99, "2024-12-31")
        };
        
        System.out.println("Product Catalog:\n");
        for (Product product : products) {
            product.displayDetails();
            System.out.println("--------------------");
        }
    }
}