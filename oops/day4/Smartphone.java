public class Smartphone {
    String brand;
    String model;

    public Smartphone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // This is the "magic" method name you were looking for
    @Override
    public String toString() {
        return "Smartphone: " + brand + " " + model;
    }

    public static void main(String[] args) {
        Smartphone myPhone = new Smartphone("Apple", "iPhone 15");
        
        // You don't call .toString() here, but Java runs it anyway!
        System.out.println(myPhone); 
    }
}
