public class SimpleHashtable {

    private StoredPlayers[] hashtable;

    public SimpleHashtable()
    {
        hashtable = new StoredPlayers[10];
    }

    private int hashKey(String key) {

        return key.length() % hashtable.length;
    }

    public void put(String key, Player value) {

        int hashedKey = hashKey(key);

        if (isOccupied(hashedKey))
        {

            int stoppingIndex = hashedKey;

            if (hashedKey == hashtable.length - 1)
            {
                hashedKey = 0;
            }
            else
            {
                hashedKey++;
            }

            while (hashedKey != stoppingIndex && hashtable[hashedKey] != null && !hashtable[hashedKey].key.equals(key))
            {
                hashedKey = (hashedKey + 1) % hashtable.length;
            }

        }

        if (isOccupied(hashedKey))
        {
            System.out.println("There is an elemet at position " + hashedKey);
        }
        else
        {
            hashtable[hashedKey] = new StoredPlayers(key, value);
        }

    }

    public Player get(String key)
    {
        int hashedKey = findKey(key);

        if (hashedKey == -1)
        {
            return null;
        }

        return hashtable[hashedKey].value;
    }

    public Player remove(String key)
    {
        int hashedKey = findKey(key);

        if (hashedKey == -1)
        {
            return null;
        }

        Player removedPlayer = hashtable[hashedKey].value;
        hashtable[hashedKey] = null;

        StoredPlayers[] aHashTable = hashtable;
        hashtable = new StoredPlayers[aHashTable.length];

        for (int i = 0; i < aHashTable.length; i++)
        {
            if (aHashTable[i] != null)
            {

                put(aHashTable[i].key, aHashTable[i].value);
            }
        }

        return removedPlayer;
    }

    private int findKey(String key)
    {
        int hashedKey = hashKey(key);

        if (hashtable[hashedKey] != null && hashtable[hashedKey].key.equals(key))
        {
            return hashedKey;
        }

        int stoppingIndex = hashedKey;
        hashedKey = (hashedKey + 1) % hashtable.length;

        while (hashedKey != stoppingIndex && hashtable[hashedKey] != null && !hashtable[hashedKey].key.equals(key))
        {
            hashedKey = (hashedKey + 1) % hashtable.length;
        }

        if (hashtable[hashedKey] != null && hashtable[hashedKey].key.equals(key))
        {
            return hashedKey;
        }

        return -1;
    }

    private boolean isOccupied(int index)
    {
        return hashtable[index] != null;
    }

    public void printHashTable()
    {
        for (int i = 0; i < hashtable.length; i++)
        {
            System.out.println("Element " + i + " " + hashtable[i]);
        }
    }

}