// Mahsulot: nomi, narxi va miqdori
public class Product {
    String name;
    int price;      // bitta mahsulot narxi (so'm)
    int quantity;   // ombordagi soni

    Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Shu mahsulotning umumiy qiymati
    int total() {
        return price * quantity;
    }
}
