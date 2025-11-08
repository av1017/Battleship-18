/**
 * Represents a player in the Battleship game.
 */
public class Player {
    private String username;

    /**
     * Creates a new player with the specified username.
     * @param username the player's username
     */
    public Player(String username) {
        this.username = username;
    }

    /**
     * Gets the player's username.
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the player's username.
     * @param username the new username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "Player: " + username;
    }
}
