import java.util.Random;
import java.util.ArrayList;

public class Main {

    public static void main (String[] args)
    {
        CardDeck deck = new CardDeck (30);
        LinkedStack discarded = new LinkedStack ();
        ArrayList<Player> hand = new ArrayList<Player>();

        Random random = new Random();

        String[] names = {
                "Twilight Sparkle",
                "Rainbow Dash",
                "Pinkie Pie",
                "Fluttershy",
                "Rarity",
                "Apple Jack",
                "Spike",
                "Princess Celestia" ,
                "Princess Luna",
                "Princess Cadence"
        };

        ArrayList<Player> cards = new ArrayList<Player>();

        for(int i = 0; i < 30; i++)
        {
            cards.add(new Player(i + 1, names[i % names.length], random.nextInt(100) + 1));
        }

        while (!cards.isEmpty())
        {
            int index = random.nextInt(cards.size());
            deck.push(cards.remove(index));
        }

        int round = 1;

        while (!deck.isEmpty())
        {
            System.out.print("+*-====== Round ");
            System.out.print(round);
            System.out.println(" ======*+");

            int command = random.nextInt(3);
            int x = random.nextInt(5) + 1;

            if (command == 0)
            {
                System.out.print("!!! Draw ");
                System.out.print(x);
                System.out.println(" card/s !!!");

                for (int i = 0; i < x && !deck.isEmpty(); i++)
                {
                    hand.add(deck.pop());
                }
            }
            else if (command == 1)
            {
                System.out.print("_- Discard ");
                System.out.print(x);
                System.out.println(" card/s -_");

                for (int i = 0; i < x && !hand.isEmpty(); i++)
                {
                    Player card = hand.removeLast();
                    discarded.push(card);
                }
            }
            else
            {
                System.out.print("==~~ Get ");
                System.out.print(x);
                System.out.println(" card/s from the discarded pile ~~==");

                for (int i = 0; i < x && !discarded.isEmpty(); i++)
                {
                    hand.add(discarded.pop());
                }
            }

            // info after every round
            System.out.println();
            System.out.println("<<<Cards currently held: ");
            if (hand.isEmpty())
            {
                System.out.println("{none}");
            }
            for (Player card : hand)
            {
                System.out.println(card);
            }
            System.out.println();
            System.out.print("<<<Cards remaining in deck: ");
            System.out.println(deck.size());
            System.out.print("<<<Cards in discarded pile: ");
            System.out.println(discarded.size());
            System.out.println();

            round++;
        }

        System.out.println("{+*===----player deck is empty. Game over!----===*+}");
    }
}
