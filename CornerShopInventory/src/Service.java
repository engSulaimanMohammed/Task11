public class Service implements Sellable {
    private String name;
    private double price;
    private double minutes;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else {
            this.name = name;
        }
    }

    @Override
    public void printAllInfo() {
        System.out.println("[Service] " + name + "  "
                + String.format("%.2f", price) + " OMR  "
                + minutes + " min");
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getCategory() {
        return "Service";
    }

    public void setPrice(double price) {
        if (price < 0 || price > 10000) {
           IO.println("Price out of range.");
        } else {
            this.price = price;
        }
    }

    public double getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        if (minutes <= 0) {
            this.minutes = 0;
        } else {
            this.minutes = minutes;
        }
    }
}
