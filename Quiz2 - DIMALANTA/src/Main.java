import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args)
    {
        List<Player> playerList = new ArrayList<>();

        playerList.add(new Player(1, "Bergr", 667));
        playerList.add(new Player(2, "TYlord", 967));
        playerList.add(new Player(3, "Pinkiepie", 9999));

        System.out.println(playerList.get(1) + "\n");

        playerList.add(2, new Player(4, "NyanCat", 999));

        Player removedPlayer = playerList.remove(1);
        System.out.println("Removed player: " + removedPlayer + "\n");

        System.out.println("Size after player removed: " + playerList.size());

        boolean hasPlayer = playerList.contains(new Player(3,"Pinkiepie",9999));
        System.out.println("Found Player : " + hasPlayer + "\n\n");

        int playerIndex = playerList.indexOf(new Player(4, "NyanCat", 999));
        System.out.println("Index of Player: " + playerIndex + "\n\n");

        for (Player p : playerList)
        {
            System.out.println(p);
        }
    }
}