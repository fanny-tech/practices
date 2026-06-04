package GenericResponsitory;

public class Product {
    private String productname;

    public Product(String productname) {
        this.productname = productname;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productname='" + productname + '\'' +
                '}';
    }
}
