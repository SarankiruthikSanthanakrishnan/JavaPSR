
/*
1. Encapsulation is the process of wrapping data and methods into a single class.
2. It protects data by restricting direct access using the private keyword.
3. Controlled access is provided through getter and setter methods.

Slogan : "Show What Is Needed, Hide What Is Not Needed!"

*/

package Day11;

class Product {
    private String name;
    String description;
    private double price;
    private int quantity;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.quantity = 1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = 1;
    }

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    void displayProduct() {
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

}

public class Ecommerce {
    public static void main(String[] args) {
        Product p1 = new Product("Pen", "A Hero Pen", 50.0, 100);
        Product p2 = new Product("Eraser", 5.0);
        Product p3 = new Product("Scale", "30cm Scale", 15.0, 10);
        Product p4 = new Product("Sharpner", "Apsara Sharpner", 5.0, 106);
        Product p5 = new Product("Unruled Note", "Long Size Note", 40.0, 150);

        Product[] products = {
                p1, p2, p3, p4, p5
        };

        Product max = products[0];
        for (Product p : products) {
            if (p.getPrice() > max.getPrice()) {
                max = p;
            }
        }
        System.out.println("Product with Maximum Price:");
        max.displayProduct();

    }
}
