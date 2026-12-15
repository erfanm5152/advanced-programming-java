import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        int numberOfPlayers = scanNumberOfPlayers();
        int chosenType = choseType();
        Game game = null;
        switch (chosenType) {
            case 1:
                game = new Game(numberOfPlayers);
                break;
            case 2:
                game = new Game(numberOfPlayers, getPlayersNames(numberOfPlayers));
                break;
        }

        game.play();
    }

    /**
     * get names of players for multiplayer game
     *
     * @param size number of players
     * @return list of names
     */
    public static String[] getPlayersNames(int size) {
        String[] temp = new String[size];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < size; i++) {
            System.out.println("player " + (i + 1) + " name: ");
            temp[i] = scanner.nextLine();
            if (temp[i].startsWith("bot")) {
                System.out.println("try again.");
                i--;
            }
        }
        System.out.println();
        return temp;
    }

    /**
     * chose type of the game
     *
     * @return
     */
    public static int choseType() {
        int temp = 0;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("chose type of the game:");
            System.out.println("1) play with bot");
            System.out.println("2) multiplayer");
            temp = scanner.nextInt();
        } while (temp > 2 || temp < 1);
        System.out.println();
        return temp;
    }

    /**
     * scan number of players
     *
     * @return
     */
    public static int scanNumberOfPlayers() {
        int temp = 0;
        Scanner scanner = new Scanner(System.in);
        scanner.reset();
        System.out.println("Enter the number of players:( Between 3 and 5 )");
        do {
            temp = scanner.nextInt();
            if (temp < 3 || temp > 5) {
                System.out.println("Try again.");
            }
        } while (temp > 5 || temp < 3);
        return temp;
    }
}
