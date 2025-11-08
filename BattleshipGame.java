import java.util.Scanner;

/**
 * Main class for the Battleship game.
 * Handles game initialization and user interaction.
 */
public class BattleshipGame {
    private Player player;
    private Scanner scanner;

    /**
     * Creates a new Battleship game instance.
     */
    public BattleshipGame() {
        scanner = new Scanner(System.in);
    }

    /**
     * Prompts the user to enter their username.
     */
    public void enterUsername() {
        System.out.println("Welcome to Battleship!");
        System.out.print("Please enter your username: ");
        String username = scanner.nextLine().trim();

        // Validate username is not empty
        while (username.isEmpty()) {
            System.out.print("Username cannot be empty. Please enter your username: ");
            username = scanner.nextLine().trim();
        }

        player = new Player(username);
        System.out.println("\nHello, " + player.getUsername() + "! Let's play Battleship!");
    }

    /**
     * Gets the current player.
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Starts the game.
     */
    public void start() {
        enterUsername();
        // TODO: Add game logic here
        System.out.println("\nGame setup will continue...");
    }

    /**
     * Closes the scanner and cleans up resources.
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }

    /**
     * Main entry point for the Battleship game.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        BattleshipGame game = new BattleshipGame();
        try {
            game.start();
        } finally {
            game.close();
        }
    }
}
