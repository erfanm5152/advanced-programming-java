import java.time.LocalDate;
import java.util.Scanner;

/**
 * main class for run
 */
public class Main {
    public static void main(String[] args) {
        // create inventory ,basket ,scanner
        Inventory inventory = new Inventory();
        String[] command;
        Scanner scanner = new Scanner(System.in);
        Basket basket = new Basket();


        //create products
        Product carrot = new Product("Carrot", "Vegetables", 5, 20,
                LocalDate.of(2020, 3, 15), LocalDate.of(2021, 3, 15));
        Product apple = new Product("Apple", "Fruits", 10, 50,
                LocalDate.of(2020, 4, 1), LocalDate.of(2020, 8, 1));
        Product eggs = new Product("12xEggs", "Egg", 100, 40,
                LocalDate.of(2020, 1, 1), LocalDate.of(2020, 6, 1));
        Product oats = new Product("Oats", "Grains", 70, 100,
                LocalDate.of(2020, 6, 1), LocalDate.of(2021, 1, 1));
        Product salmon = new Product("Salmon", "SeaFood", 150, 250,
                LocalDate.of(2020, 1, 1), LocalDate.of(2020, 2, 1));
        Product stake = new Product("Stake", "Meat", 800, 1000,
                LocalDate.of(2020, 3, 1), LocalDate.of(2020, 9, 1));
        Product milk = new Product("Milk", "Dairy", 100, 20,
                LocalDate.of(2020, 1, 10), LocalDate.of(2020, 1, 25));
        Product cheese = new Product("Cheese", "Dairy", 150, 10,
                LocalDate.of(2020, 2, 1), LocalDate.of(2020, 3, 15));


        //add products to the inventory
        inventory.add(carrot, 10);
        inventory.add(apple, 50);
        inventory.add(eggs, 20);
        inventory.add(oats, 45);
        inventory.add(salmon, 5);
        inventory.add(stake, 5);
        inventory.add(milk, 20);
        inventory.add(cheese, 50);

        //print list of the inventory
        System.out.println(inventory);
        while (true) {
            command = scanner.nextLine().split(" ");
            diagnosis(command, inventory, basket);
            inventory.cleaningProducts();
            if (command[0].equals("checkout")) {
                break;
            }
        }
        return;
    }

    /**
     * for diagnosis the command
     *
     * @param command   that command
     * @param inventory inventory
     * @param basket    basket
     */

    public static void diagnosis(String[] command, Inventory inventory, Basket basket) {
        Product temp;
        if (command[0].equals("add")) {
            temp = inventory.getKeys().get(Integer.parseInt(command[1]) - 1);
            inventory.decrease(temp);
            basket.add(temp);
        } else if (command[0].equals("remove")) {
            temp = basket.getProduct(Integer.parseInt(command[1]) - 1);
            basket.remove(temp);
            inventory.increase(temp);
        } else if (command[0].equals("cart")) {
            System.out.println("Itemsincart:");
            System.out.println(basket);
        } else if (command[0].equals("products")) {
            System.out.println(inventory);
        } else if (command[0].equals("checkout")) {
            System.out.println("It was a pleasure doing business with you.");
        }
    }
}
