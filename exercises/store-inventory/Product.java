import java.time.LocalDate;
import java.util.Objects;

/**
 * a class for the product
 *
 * @author emp81
 * @version 0.1
 */
public class Product {
    //name of the product
    private String name;
    //category of the product
    private String category;
    //weight of the product
    private double weight;
    //price of the product
    private double price;
    //manufacture date of the product
    private LocalDate manufactureDate;
    //expiration date of the product
    private LocalDate expirationDate;

    /**
     * a constructor for create a new product
     *
     * @param name            name of the product
     * @param category        category of the product
     * @param weight          weight of the product
     * @param price           price of the product
     * @param manufactureDate manufacture date of the product
     * @param expirationDate  expiration date of the product
     */
    public Product(String name, String category, double weight, double price,
                   LocalDate manufactureDate, LocalDate expirationDate) {
        this.name = name;
        this.category = category;
        this.weight = weight;
        this.price = price;
        this.manufactureDate = manufactureDate;
        this.expirationDate = expirationDate;
        if (manufactureDate.isAfter(expirationDate)) {
            System.out.println("The expiration date must be after the date of manufacture." +
                    "Expiration and production dates moved." + "(" + name + ")");
            this.expirationDate = manufactureDate;
            this.manufactureDate = expirationDate;
        }
    }

    /**
     * for compare two products
     *
     * @param o second product
     * @return a boolean value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.weight, weight) == 0 && Double.compare(product.price, price) == 0
                && Objects.equals(name, product.name) && Objects.equals(category, product.category)
                && Objects.equals(manufactureDate, product.manufactureDate)
                && Objects.equals(expirationDate, product.expirationDate);
    }

    /**
     * for convert product to String (in JSON format)
     *
     * @return a string of product
     */
    @Override
    public String toString() {
        return "{" + '\n'
                + "  \"Product\": {\n"
                + "    \"NAME\":" + " \"" + name + "\",\n"
                + "    \"CATEGORY\":" + " \"" + category + "\",\n"
                + "    \"WEIGHT\":" + " \"" + weight + "\",\n"
                + "    \"PRICE\":" + " \"" + price + "\",\n"
                + "    \"MANUFACTURE_DATE\": " + manufactureDate + "\n"
                + "    \"EXPIRATION_DATE\": " + expirationDate + "\n"
                + "  }\n"
                + "}";
    }

    /**
     * for equals method
     *
     * @return hashcode of the product
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, category, weight, price, manufactureDate, expirationDate);
    }

    /**
     * get name of the product
     *
     * @return name of the product
     */
    public String getName() {
        return name;
    }

    /**
     * set name of the product
     *
     * @param name name of the product
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * get category of the product
     *
     * @return category of the product
     */
    public String getCategory() {
        return category;
    }

    /**
     * set category of the product
     *
     * @param category category of the product
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * get weight of the product
     *
     * @return weight of the product
     */
    public double getWeight() {
        return weight;
    }

    /**
     * set weight of the product
     *
     * @param weight weight of the product
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * get price of the product
     *
     * @return price of the product
     */
    public double getPrice() {
        return price;
    }

    /**
     * set price of the product
     *
     * @param price price of the product
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * get manufacture date of the product
     *
     * @return manufacture date of the product
     */
    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    /**
     * get expiration date of the product
     *
     * @return expiration date of the product
     */
    public LocalDate getExpirationDate() {
        return expirationDate;
    }
}
