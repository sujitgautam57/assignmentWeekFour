class FoodItem {
    private String name;
    private double price;

    FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    void displayMenuItem() {
        System.out.println("Food Item: " + name + ", Price: " + price);
    }
}

class Pizza extends FoodItem {
    private String size;
    private String[] toppings;

    Pizza(String name, double price, String size, String[] toppings) {
        super(name, price);
        this.size = size;
        this.toppings = toppings;
    }

    void displayMenuItem() {
        String toppingList = "";
        for (int i = 0; i < toppings.length; i++) {
            toppingList = toppingList + toppings[i];
            if (i != toppings.length - 1) {
                toppingList = toppingList + ", ";
            }
        }
        System.out.println("Pizza: " + getName() + ", Price: " + getPrice() + ", Size: " + size + ", Toppings: " + toppingList);
    }
}

class Burger extends FoodItem {
    private boolean cheese;
    private String pattyType;

    Burger(String name, double price, boolean cheese, String pattyType) {
        super(name, price);
        this.cheese = cheese;
        this.pattyType = pattyType;
    }

    void displayMenuItem() {
        System.out.println("Burger: " + getName() + ", Price: " + getPrice() + ", Cheese: " + cheese + ", Patty: " + pattyType);
    }
}

class Salad extends FoodItem {
    private String[] ingredients;

    Salad(String name, double price, String[] ingredients) {
        super(name, price);
        this.ingredients = ingredients;
    }

    void displayMenuItem() {
        String ingredientList = "";
        for (int i = 0; i < ingredients.length; i++) {
            ingredientList = ingredientList + ingredients[i];
            if (i != ingredients.length - 1) {
                ingredientList = ingredientList + ", ";
            }
        }
        System.out.println("Salad: " + getName() + ", Price: " + getPrice() + ", Ingredients: " + ingredientList);
    }
}

public class FoodOrderApp {
    public static void main(String[] args) {
        String[] pizzaToppings = {"Cheese", "Mushroom", "Olives"};
        Pizza pizza = new Pizza("Veggie Pizza", 650, "Medium", pizzaToppings);

        Burger burger = new Burger("Classic Burger", 350, true, "Chicken");

        String[] saladIngredients = {"Lettuce", "Tomato", "Cucumber"};
        Salad salad = new Salad("Garden Salad", 250, saladIngredients);

        pizza.displayMenuItem();
        burger.displayMenuItem();
        salad.displayMenuItem();
    }
}
