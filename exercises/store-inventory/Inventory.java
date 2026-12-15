import java.util.*;

/**
 * Class as a warehouse
 *
 * @author emp81
 * @version 0.1
 */
public class Inventory {
    // hashmap of product to number
    private HashMap<Product, Integer> reservoir;

    /**
     * a constructor for create new inventory
     */
    public Inventory() {
        this.reservoir = new HashMap<>();
    }

    /**
     * add a product & number of the product to the hashMap
     *
     * @param product product
     * @param number  number of product
     */
    public void add(Product product, int number) {
        this.reservoir.put(product, number);
    }

    /**
     * remove a product from hashmap
     *
     * @param product
     */
    private void remove(Product product) {
        this.reservoir.remove(product);
    }

    /**
     * decrase the number of a product
     *
     * @param product that product
     */
    public void decrease(Product product) {
        changeNumber(product, reservoir.get(product) - 1);
    }

    /**
     * increase the number of a product
     *
     * @param product that product
     */
    public void increase(Product product) {
        if (reservoir.containsKey(product)) {
            changeNumber(product, reservoir.get(product) + 1);
        } else {
            add(product, 1);
        }
    }

    /**
     * @return an arrayList from keys of the hash map
     */
    public ArrayList<Product> getKeys() {
        return new ArrayList<Product>(reservoir.keySet());
    }

    /**
     * convert inventory to string
     *
     * @return string of inventory
     */
    @Override
    public String toString() {
        String temp = "";
        if (size() != 0) {
            int i = 1;
            for (Product product : getKeys()) {
                temp += i + ")" + product.toString() + "instock:" + reservoir.get(product) + "\n";
                i++;
            }
        } else {
            temp += "We are out of stock.";
        }
        return temp;
    }

    /**
     * change number of product in the hashMap
     *
     * @param product   that product
     * @param newNumber new number of the product
     */
    private void changeNumber(Product product, int newNumber) {
        Iterator<Map.Entry<Product, Integer>> iterator = this.reservoir.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Product, Integer> temp = iterator.next();
            if (temp.getKey().equals(product)) {
                temp.setValue(newNumber);
                break;
            }
        }
    }

    /**
     * Delete products with zero numbers
     */
    public void cleaningProducts() {
        for (Product product : getKeys()) {
            if (reservoir.get(product) == 0) {
                remove(product);
            }
        }
    }

    /**
     * @return size of the hash map
     */
    private int size() {
        return reservoir.size();
    }

    /**
     * get the hashmap
     *
     * @return the hashmap
     */
    public HashMap<Product, Integer> getReservoir() {
        return reservoir;
    }

    /**
     * set the hashmap
     *
     * @param reservoir the hashMap
     */
    public void setReservoir(HashMap<Product, Integer> reservoir) {
        this.reservoir = reservoir;
    }
}
