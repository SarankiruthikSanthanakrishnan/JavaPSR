
package Day11;

class Product {
    private String name;
    private String category;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    void displayProduct() {
        System.out.println("Product Name: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: ₹" + price);
    }
}

class Electronics extends Product {
    public Electronics(String name, String category, double price) {
        super(name, category, price);
    }

    @Override
    public void displayProduct() {
        System.out.println("Electronics Product Name: " + getName());
        System.out.println("Category: " + getCategory());
        System.out.println("Price: ₹" + (getPrice() - getPrice() * 0.10));
    }
}

class Clothing extends Product {
    public Clothing(String name, String category, double price) {
        super(name, category, price);
    }

    @Override
    void displayProduct() {
        System.out.println("Clothing Product Name: " + getName());
        System.out.println("Category: " + getCategory());
        System.out.println("Price: ₹" + (getPrice() - getPrice() * 0.10));
    }
}

public class ProductCategory {
    public static void main(String[] args) {
        Product p1 = new Electronics("Smartphone", "Electronics", 699.99);
        Product p2 = new Clothing("T-Shirt", "Clothing", 19.99);
        Product p3 = new Electronics("Laptop", "Electronics", 1299.99);
        p1.displayProduct();
        p2.displayProduct();
        p3.displayProduct();
    }
}
