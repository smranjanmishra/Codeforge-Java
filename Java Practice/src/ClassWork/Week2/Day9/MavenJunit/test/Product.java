package ClassWork.Week2.Day9.MavenJunit.test;

public class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        if (id <= 0) throw new IllegalArgumentException("Invalid ID");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }
}
