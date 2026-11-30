public class Main{

    public static void main(String[] args)
    {
        Player pony1 = new Player(1, "PinkiePie",99999);
        Player pony2 = new Player(2, "RainbowDash", 679);
        Player pony3 = new Player(3, "Rarity", 600);
        Player pony4 = new Player(4, "AppleJack", 800);
        Player pony5 = new Player(5, "FlutterShy", 10693);
        Player pony6 = new Player(6, "TwilightSparkle", 996769);
        Player pony7 = new Player(7, "Spike", 67);
        Player pony8 = new Player(8, "Princess Cadence", 10000);
        Player pony9 = new Player(9, "Princess Luna", 100000);
        Player pony10 = new Player(10, "Princess Celestia", 100000);

        System.out.println("All containing elements");
        System.out.println(pony1);
        System.out.println(pony2);
        System.out.println(pony3);
        System.out.println(pony4);
        System.out.println(pony5);
        System.out.println(pony6);
        System.out.println(pony7);
        System.out.println(pony8);
        System.out.println(pony9);
        System.out.println(pony10);

        SimpleHashtable hashtable = new SimpleHashtable();

        hashtable.put(pony1.username, pony1);
        hashtable.put(pony2.username, pony2);
        hashtable.put(pony3.username, pony3);
        hashtable.put(pony4.username, pony4);
        hashtable.put(pony5.username, pony5);
        hashtable.put(pony6.username, pony6);
        hashtable.put(pony7.username, pony7);
        hashtable.put(pony8.username, pony8);
        hashtable.put(pony9.username, pony9);
        hashtable.put(pony10.username, pony10);

        hashtable.printHashTable();
        System.out.print("+* = Removed: ");
        System.out.print(hashtable.remove("Spike"));
        System.out.println(" = *+");

        hashtable.printHashTable();

    }
}
