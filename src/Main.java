// Ombor mahsulotlarini hisoblash
// Talaba: Tojiyev Asomiddin, DI-123 guruh
public class Main {
    public static void main(String[] args) {
        Warehouse w = new Warehouse();

        // 1. Mahsulot qo'shish
        w.add("Guruch", 15000, 120);
        w.add("Yog'", 22000, 60);
        w.add("Shakar", 12000, 200);
        w.add("Choy", 35000, 40);
        w.print();

        // 2. Miqdorni yangilash
        System.out.println();
        w.updateQuantity("Yog'", 85);
        w.updateQuantity("Choy", 25);
        w.updateQuantity("Un", 10);
        w.print();

        // 3. Hisob-kitob
        System.out.println("\nUmumiy ombor qiymati: " + w.totalValue() + " so'm");
        Product e = w.mostExpensive();
        Product q = w.mostQuantity();
        System.out.println("Eng qimmat mahsulot:  " + e.name + " (" + e.price + " so'm)");
        System.out.println("Eng ko'p qolgan:      " + q.name + " (" + q.quantity + " ta)");
    }
}
