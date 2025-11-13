public class ElectronicItem extends Product {
    private int warrantyMonths;

    public ElectronicItem(int productId, String name, double price, int warrantyMonths) {
        super(productId, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDescription() {
        return "ElectronicItem{" +
                "warrantyMonths=" + warrantyMonths +
                ", productId=" + productId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

}
