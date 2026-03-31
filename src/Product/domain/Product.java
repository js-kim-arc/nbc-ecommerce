package src.Product.domain;

public class Product {

    private String name;
    private int price;
    private String description;
    private int stock;

    public Product(String name, int price, String description, int stock) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getDescription() { return description; }
    public int getStock() { return stock; }

    public void setName(String name) { this.name = name; }
    public void setPrice(int price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }
    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("재고는 0 이상이어야 합니다. 현재 재고를 유지합니다.");
            return;
        }
        this.stock = stock;
    }
}