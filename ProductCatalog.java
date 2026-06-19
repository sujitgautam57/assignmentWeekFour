class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Product: " + name + ", Price: " + price);
    }
}

class Electronics extends Product {
    int warrantyPeriod;

    Electronics(String name, double price, int warrantyPeriod) {
        super(name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    void displayDetails() {
        System.out.println("Electronics: " + name + ", Price: " + price + ", Warranty: " + warrantyPeriod + " months");
    }
}

class Clothing extends Product {
    String size;
    String material;

    Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }

    void displayDetails() {
        System.out.println("Clothing: " + name + ", Price: " + price + ", Size: " + size + ", Material: " + material);
    }
}

class Grocery extends Product {
    String expiryDate;

    Grocery(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }

    void displayDetails() {
        System.out.println("Grocery: " + name + ", Price: " + price + ", Expiry: " + expiryDate);
    }
}

public class ProductCatalog {
    public static void main(String[] args) {
        Product[] products = new Product[3];
        products[0] = new Electronics("Laptop", 75000, 24);
        products[1] = new Clothing("T-Shirt", 800, "M", "Cotton");
        products[2] = new Grocery("Milk", 90, "2026-06-25");

        for (int i = 0; i < products.length; i++) {
            products[i].displayDetails();
        }
    }
}
