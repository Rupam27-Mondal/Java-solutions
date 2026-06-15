package EcommercePlatformSearch;

public class Product {
    //productId, productName, and category.

    private int productId;
    private String productName;
    private String category;

    public Product(int productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }


    public String getCategory() {
        return category;
    }
    public String getProductName() {
        return productName;
    }
    public int getProductId() {
        return productId;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId +
                ", Name: " + productName +
                ", Category: " + category;
    }


}
