public class Player
{
    int ID;
    String username;
    int level;

    public Player(int ID, String name, int level) {
        this.ID = ID;
        this.username = name;
        this.level = level;
    }

    @Override
    public String toString() {
        return "Player: { " +
                "ID = " + ID +
                ", name = '" + username + '\'' +
                ", level = " + level + "}";
    }
}
