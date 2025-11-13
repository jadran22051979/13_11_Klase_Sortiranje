public class Book extends Product {
    private String author;
    private String isbn;

    public Book(int productId, String name, double price, String author, String isbn) {
        super(productId, name, price);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String getDescription() {
        return "Book{" +
                "author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", productId=" + productId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }


}
