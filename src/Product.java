public abstract class Product implements Comparable<Product> {
    protected int productId;
    protected String name;
    protected double price;

    public abstract String getDescription();

    public String getProductInfo() {
        return "Product{" +
                ", productId=" + productId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public int compareTo(Product other) {
        return Double.valueOf(price).compareTo(Double.valueOf(other.price));
    }
}
