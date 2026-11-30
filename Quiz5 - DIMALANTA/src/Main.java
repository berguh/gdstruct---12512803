import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {

        String[] ponies =
                {
                        //Mane Six
                        "Applejack - Earth Pony part of Mane Six", "Pinkie Pie - Earth Pony part of Mane Six",
                        "Rainbow Dash - Pegasus Pony part Mane Six", "Fluttershy - Pegasus Pony part of Mane Six",
                        "Rarity - Unicorn Pony part of Mane Six",
                        "Twilight Sparkle - Alicorn Pony Princess part of Mane Six",

                        //Earth pony
                        "Big McIntosh - Earth Pony", "Apple Bloom - Earth Pony",
                        "Granny Smith - Earth Pony", "Maud Pie - Earth Pony",
                        "Cheerilee - Earth Pony",

                        //Pegasus
                        "Scootaloo - Pegasus Pony", "Derpy - Pegasus Pony", "Soarin - Pegasus Pony",

                        //Unicron
                        "Sweetie Belle - Unicorn Pony", "Trixie - Unicorn Pony",
                        "Starlight Glimmer - Unicorn Pony", "Sunburst - Unicorn Pony",
                        "Shining Armor - Unicorn Pony", "Sunset Shimmer - Unicorn Pony",

                        //Alicorn
                        "Princess Celestia - Alicorn Princess Pony",
                        "Princess Luna - Alicorn Princess Pony", "Princess Cadance - Alicorn Princess Pony",

                        //Dragon
                        "Spike - Dragon",

                        //Zebra
                        "Zecora - Zebra",

                        //Villain
                        "Discord - Villain Draconequs", "Queen Chrysalis - Villain Changeling",
                        "King Sombra - Villain Unicorn", "Lord Tirek - Villain Centaur",
                        "Cozy Glow - Villain Pegasus Pony"
                };

                Scanner scanner = new Scanner(System.in);
                System.out.print("Enter a character name: ");
                String name = scanner.nextLine();

                System.out.println(nameSearch(ponies, name));
    }

    public static String nameSearch(String[] input, String name)
    {
        for (int i = 0; i < input.length; i++)
        {
            int dash = input[i].indexOf(" - ");
            String ponyName = input[i].substring(0, dash);

            if (ponyName.equalsIgnoreCase(name.trim()))
            {
                return input[i];
            }
        }

        return "Character not found";
    }
}