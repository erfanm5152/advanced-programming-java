import java.util.ArrayList;

/**
 * Class as a shopping cart
 *
 * @author emp81
 * @version 0.1
 */
public class Basket {
    //list of the products
    private ArrayList<Product> products;

    /**
     * for create new basket
     */
    public Basket() {
        this.products = new ArrayList<>();
    }

    /**
     * add a product to the basket
     *
     * @param product that product
     */
    public void add(Product product) {
        this.products.add(product);
    }

    /**
     * remove a product from the basket
     *
     * @param product that product
     */
    public void remove(Product product) {
        this.products.remove(product);
    }

    /**
     * calculate total price of the basket
     *
     * @return total price of the basket
     */
    private double calculatePrice() {
        double totalPrice = 0;
        for (Product temp : this.products) {
            totalPrice += temp.getPrice();
        }
        return totalPrice;
    }

    /**
     * convert the basket to string
     *
     * @return string of the basket
     */
    @Override
    public String toString() {
        String string = "";
        if (size() != 0) {
            int i = 1;
            for (Product product : this.products) {
                string += i + ")" + product.toString() + "\n";
                i++;
            }
            string += "total price = " + calculatePrice();
        } else {
            string += "List is empty.";
        }
        return string;
    }

    /**
     * get a product with index
     *
     * @param index index of the product
     * @return that product
     */
    public Product getProduct(int index) {
        return products.get(index);
    }

    /**
     * @return size of the basket
     */
    private int size() {
        return products.size();
    }

    /**
     * @return list of the products
     */
    public ArrayList<Product> getProducts() {
        return products;
    }

    /**
     * set list of the products
     *
     * @param products list of the products
     */
    public void setProducts(ArrayList<Product> products) {
        this.products = products;
    }
}
