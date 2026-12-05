public class override {
    void filterProducts(String c) {
        System.out.println("c: " + c);
    }
    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Price Range: " + minPrice+ " - " + maxPrice);
    }
    void filterProducts(String brand, int option) {
        System.out.println("Brand: " + brand);
    }
    void filterProducts(String c,double minPrice, double maxPrice) {
        System.out.println("c: " + c);
        System.out.println("Price: " + minPrice+ " - " + maxPrice);
    }
    void filterProducts(String c,double minPrice, double maxPrice,String brand) {
        System.out.println("c: " + c);
        System.out.println("Price: " + minPrice+ " - " + maxPrice);
        System.out.println("Brand: " + brand);
    }
    public static void main(String[] args) {
        override m = new override();
        m.filterProducts("Electronics");
        m.filterProducts(500, 2000);
        m.filterProducts("Samsung", 1);
        m.filterProducts("Electronics", 500, 2000);
        m.filterProducts("Electronics", 500, 2000, "Samsung");
    }
}
