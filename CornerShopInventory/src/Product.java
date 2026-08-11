public class Product implements Sellable {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else {
            this.name = name;
        }
    }

    @Override
    public void printAllInfo() {
        System.out.println("Product: " + name + " | "
                + String.format("%.2f", price) + " OMR | qty " + quantity);
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String getCategory() {
        return "Product";
    }

    public void setPrice(Double price) {
        if (price < 0 || price > 10000) {
            IO.println("Price out of range.");
        } else {
            this.price = price;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1 || quantity > 100) {
            IO.println("Quantity must be 1 to 100 .");
        } else {
            this.quantity = quantity;
        }
    }
}