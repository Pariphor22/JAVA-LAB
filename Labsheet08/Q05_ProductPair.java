// Q5. Product Pair
class Product<T, U> {
    private T productId;
    private U price;

    Product(T productId, U price) {
        this.productId = productId;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId + ", Price: " + price);
    }
}

public class Q05_ProductPair {
    public static void main(String[] args) {
        Product<Integer, Double> p1 = new Product<>(101, 499.50);
        Product<Integer, Double> p2 = new Product<>(102, 799.00);
        Product<Integer, Double> p3 = new Product<>(103, 1299.99);

        p1.display();
        p2.display();
        p3.display();
    }
}
