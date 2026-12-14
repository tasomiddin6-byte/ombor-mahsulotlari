import java.util.ArrayList;

// Ombor
public class Warehouse {
    ArrayList<Product> products = new ArrayList<>();

    // Yangi mahsulot qo'shish
    void add(String name, int price, int quantity) {
        products.add(new Product(name, price, quantity));
        System.out.println("Qo'shildi: " + name);
    }

    // Miqdorni yangilash
    void updateQuantity(String name, int newQuantity) {
        for (Product p : products) {
            if (p.name.equals(name)) {
                System.out.println(name + ": " + p.quantity + " -> " + newQuantity + " ta");
                p.quantity = newQuantity;
                return;
            }
        }
        System.out.println(name + " topilmadi");
    }

    // Umumiy ombor qiymati
    int totalValue() {
        int sum = 0;
        for (Product p : products) {
            sum += p.total();
        }
        return sum;
    }

    // Eng qimmat mahsulot
    Product mostExpensive() {
        Product max = products.get(0);
        for (Product p : products) {
            if (p.price > max.price) max = p;
        }
        return max;
    }

    // Eng ko'p qolgan mahsulot
    Product mostQuantity() {
        Product max = products.get(0);
        for (Product p : products) {
            if (p.quantity > max.quantity) max = p;
        }
        return max;
    }

    void print() {
        System.out.println("\n--- Ombordagi mahsulotlar ---");
        for (Product p : products) {
            System.out.printf("%-10s %8d so'm x %3d ta = %10d so'm%n", p.name, p.price, p.quantity, p.total());
        }
    }
}
