import java.util.Random;
import java.util.Scanner;

public class Main{

    public static void main(String[] args)
    {

        ArrayQueue queue = new ArrayQueue (10);
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int PlayerId = 1;
        int matchCount = 0;
        int turn = 1;

        while (matchCount < 10)
        {
            System.out.print("+*==== Turn ");
            System.out.print(turn);
            System.out.println(" ====*+");

            int x = random.nextInt(7) + 1;

            System.out.print("{_+*==== ");
            System.out.print(x);
            System.out.println(" Player/s Joined the queue===*+_");

            for (int i = 0; i < x; i++)
            {
                Player player = new Player (PlayerId, "Player" + PlayerId, random.nextInt(100) + 1);

                queue.add(player);

                System.out.println(player);

                PlayerId++;
            }

            while (queue.size() >= 5 && matchCount < 10)
            {
                matchCount++;

                System.out.print("+*-=== GAME ");
                System.out.print(matchCount);
                System.out.println(" ===-*+");

                for(int i = 0; i < 5; i++)
                {
                    System.out.println(queue.remove());
                }
            }

            System.out.print("+*------ PLAYER IN QUEUE ");
            System.out.print(queue.size());
            System.out.println(" -----*+");

            queue.printQueue();

            System.out.print("- - - MATCH COUNT ");
            System.out.print(matchCount);
            System.out.println(" - - -");

            if(matchCount < 10)
            {
                System.out.println("{press enter to end turn}");

                scanner.nextLine();
            }

            turn++;
        }

        System.out.println( "{--- 10 GAMES COMPLETED ---}");

    }
}