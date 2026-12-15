
import java.lang.reflect.Array;
import java.util.*;

/**
 * a class for game
 *
 * @author emp81
 * @version 0.1
 */
public class Game {
    //board game of the game
    private BoardGame boardGame;
    //scanner of the game
    private Scanner scanner;
    //direction of game
    private Direction direction;
    //list of players of game
    private Player[] players;
    // random object
    private Random random;
    // current player of game
    private Player currentPlayer;
    // number of players
    private int size;

    /**
     * create game for play with bot
     *
     * @param size number of players
     */
    public Game(int size) {
        random = new Random();
        scanner = new Scanner(System.in);
        boardGame = new BoardGame();
        direction = Direction.CLOCKWISE;
        this.size = size;
        players = new Player[size];
        createPlayersBot();

    }

    /**
     * create game for multiplayer
     *
     * @param size         number of players
     * @param playersNames names of players
     */
    public Game(int size, String[] playersNames) {
        random = new Random();
        scanner = new Scanner(System.in);
        boardGame = new BoardGame();
        direction = Direction.CLOCKWISE;
        this.size = size;
        players = new Player[size];
        createPlayersMultiPlayer(playersNames);

    }

    /**
     * play game
     */

    public void play() {
        givingCards();
        currentPlayer = getRandomPlayer();
        while (finish()) {
            System.out.println(getNumberOfCardsForEachPlayer());
            System.out.println("Direction: " + direction);
            System.out.println("Middle card:");
            boardGame.printPlayedCard();
            System.out.println("Turn: " + currentPlayer.getName());
            if (currentPlayer.getName().startsWith("bot")) {
                playBot(currentPlayer);
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else playPlayer(currentPlayer);
        }
        calculateScores();
        sort();
        showResult();
    }

    public String getNumberOfCardsForEachPlayer(){
        String temp=Screen.ANSI_YELLOW_BACKGROUND+Screen.ANSI_BLACK+"{ ";
        for (Player player:players) {
            temp+=player.getName()+": "+player.sizeOfCards()+" , ";
        }
        temp+="\b\b}"+Screen.ANSI_RESET;
        return temp;
    }

    /**
     * show result
     */
    public void showResult() {
        System.out.println("Result: ");
        int i = 1;
        for (Player player : players) {
            System.out.println(i + ") " + player);
            i++;
        }
    }

    /**
     * move of bot
     *
     * @param botPlayer
     */
    public void playBot(Player botPlayer) {
        if (possibilityOfPlaying(botPlayer)) {
            boardGame.removePlayedCard(botChose(botPlayer));
            nextPlayer();
        } else {
            boardGame.getRandomCard(botPlayer);
            System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + botPlayer.getName() + " get random card." + Screen.ANSI_RESET);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (possibilityOfPlaying(botPlayer)) {
                boardGame.removePlayedCard(botChose(botPlayer));
                nextPlayer();
            } else {
                System.out.println("The robot does not have a playable card.");
                System.out.println("The player's turn is next.");
                nextPlayer();
            }
        }
    }

    /**
     * calculate scores of players
     */
    public void calculateScores() {
        for (Player player : players) {
            player.calculateScore();
        }
    }

    /**
     * sort players by scores
     */
    public void sort() {
        Player temp;
        for (int i = 0; i < players.length; i++) {
            for (int j = i + 1; j < players.length; j++) {
                if (players[i].getScore() > players[j].getScore()) {
                    temp = players[i];
                    players[i] = players[j];
                    players[j] = temp;
                }
            }
        }
    }

    /**
     * go current player to next player
     */
    public void nextPlayer() {
        Player temp;
        int indexOfCurrentPlayer = getIndex(currentPlayer);
        int indexOfNextPlayer = 0;
        if (direction == Direction.CLOCKWISE) {
            indexOfNextPlayer = indexOfCurrentPlayer + 1;
            if (indexOfNextPlayer < size) {
                temp = players[indexOfNextPlayer];
            } else {
                temp = players[indexOfNextPlayer % size];
            }
        } else {
            indexOfNextPlayer = indexOfCurrentPlayer - 1;
            if (indexOfNextPlayer >= 0) {
                temp = players[indexOfNextPlayer];
            } else {
                temp = players[indexOfNextPlayer + size];
            }
        }
        currentPlayer = temp;
    }

    /**
     * go current player to previous player
     */
    public void previousPlayer() {
        for (int i = 0; i < size - 1; i++) {
            nextPlayer();
        }
    }

    /**
     * get index of player
     *
     * @param player
     * @return
     */
    public int getIndex(Player player) {
        for (int i = 0; i < size; i++) {
            if (players[i].equals(player)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * chose card by bot
     *
     * @param bot
     * @return
     */
    public Card botChose(Player bot) {
        for (Card temp : bot.getCards()) {
            if (boardGame.checkWithPlayedCard(temp)) {
                bot.remove(temp);
                performCardAbility(temp);
                return temp;
            }
        }
        return null;
    }

    /**
     * move for player
     *
     * @param player
     */
    public void playPlayer(Player player) {
        if (possibilityOfPlaying(player)) {
            boardGame.removePlayedCard(choseCard(player));
            nextPlayer();
        } else {
            boardGame.getRandomCard(player);
            System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + player.getName() + " get random card." + Screen.ANSI_RESET);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (possibilityOfPlaying(player)) {
                boardGame.removePlayedCard(choseCard(player));
                nextPlayer();
            } else {
                System.out.println(Screen.ANSI_WHITE_BACKGROUND + Screen.ANSI_RED + "you do not have a playable card."
                        + Screen.ANSI_RESET);
                nextPlayer();
            }
        }
    }

    /**
     * chose card for player
     *
     * @param player
     * @return
     */
    public Card choseCard(Player player) {
        Card temp = null;
        player.showCards();
        int index;
        while (true) {
            index = scanner.nextInt() - 1;
            scanner.reset();
            if (player.indexPermissibility(index)) {
                temp = player.getCard(index);
                if (boardGame.checkWithPlayedCard(temp)) {
                    player.remove(temp);
                    boardGame.removePlayedCard(temp);
                    break;
                } else {
                    System.out.println("Choose the right card.");
                }
            } else {
                System.out.println("Choose the right index.");
            }

        }
        performCardAbility(temp);
        return temp;
    }

    /**
     * check possibility of playing
     *
     * @param currentPlayer for this player
     * @return true or false
     */
    public boolean possibilityOfPlaying(Player currentPlayer) {
        for (Card temp : currentPlayer.getCards()) {
            if (boardGame.checkWithPlayedCard(temp)) {
                return true;
            }
        }
        return false;
    }

    /**
     * create players for play with bot
     */
    public void createPlayersBot() {
        players[0] = new Player("player");
        for (int i = 1; i < size; i++) {
            players[i] = new Player("bot" + i);
        }
    }

    /**
     * create players for multiplayer
     *
     * @param names
     */
    public void createPlayersMultiPlayer(String[] names) {
        for (int i = 0; i < size; i++) {
            players[i] = new Player(names[i]);
        }
    }

    /**
     * giving cards in first of the game
     */
    public void givingCards() {
        for (Player temp : players) {
            for (int i = 0; i < 7; i++) {
                temp.add(boardGame.getCard(random.nextInt(boardGame.sizeOfSaveCards())));
            }
        }
    }

    /**
     * get random player for play game
     *
     * @return
     */
    public Player getRandomPlayer() {
        return players[random.nextInt(size)];
    }

    /**
     * check end of game
     *
     * @return
     */
    public boolean finish() {
        for (Player player : players) {
            if (player.sizeOfCards() == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * get next player
     *
     * @return
     */
    public Player getNextPlayer() {
        nextPlayer();
        Player temp = currentPlayer;
        previousPlayer();
        return temp;
    }

    /**
     * print players
     */
    public void printPlayers() {
        int i = 1;
        System.out.println("chose one player:");
        for (Player temp : players) {
            System.out.println(i + ") " + temp.getName());
            i++;
        }
    }

    /**
     * check current player is bot
     *
     * @return
     */
    public boolean currentPlayerIsBot() {
        if (currentPlayer.getName().startsWith("bot")) {
            return true;
        }
        return false;
    }

    /**
     * get player in list by index
     *
     * @param index
     * @return
     */
    public Player getPlayerByIndex(int index) {
        return players[index];
    }

    /**
     * do move of cart
     *
     * @param card
     */
    public void performCardAbility(Card card) {
        if (card instanceof Capable && currentPlayer.sizeOfCards() >= 1) {
            ((Capable) card).move(this);
        }
    }

    /**
     * get direction of game
     *
     * @return
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * @return players of the game
     */
    public Player[] getPlayers() {
        return players;
    }

    /**
     * @return current player of the game
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * @return number of players
     */
    public int getSize() {
        return size;
    }

    /**
     * set current player
     *
     * @param currentPlayer
     */
    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    /**
     * set direction of game
     *
     * @param direction
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * get board of the game
     *
     * @return
     */
    public BoardGame getBoardGame() {
        return boardGame;
    }
}
