import java.util.Iterator;


public class PlayerLinkedList implements Iterable<Player> {


    private NodePlayer head;
    private int size = 0;


    public void add(Player player) {
        NodePlayer newNode = new NodePlayer(player);

        newNode.setNextPlayer(head);

        if (head != null) {
            head.setPreviousPlayer(newNode);
        }

        head = newNode;

        size++;
    }


    public void add(int index, Player player) {
        if (index < 0) {
            return;
        }
        if (index > size) {
            return;
        }
        if (index == 0) {
            add(player);
            return;
        }

        NodePlayer currentNode = head;

        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNextPlayer();
        }

        NodePlayer node = new NodePlayer(player);

        NodePlayer nextNode = currentNode.getNextPlayer();

        node.setPreviousPlayer(currentNode);
        node.setNextPlayer(nextNode);

        currentNode.setNextPlayer(node);

        if (nextNode != null) {
            nextNode.setPreviousPlayer(node);
        }

        size++;
    }

    public Player get(int index) {
        if (index < 0) {
            return null;
        }
        if (index >= size) {
            return null;
        }

        NodePlayer currentNode = head;

        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNextPlayer();
        }

        return currentNode.getPlayer();
    }

    public Player removeFirst() {
        if (head == null) {
            return null;
        }

        NodePlayer removedNode = head;

        head = head.getNextPlayer();

        if (head != null) {
            head.setPreviousPlayer(null);
        }

        size--;

        return removedNode.getPlayer();
    }

    public Player remove(int index) {
        if (index < 0) {
            return null;
        }
        if (index >= size) {
            return null;
        }
        if (index == 0) {
            return removeFirst();
        }

        NodePlayer currentNode = head;

        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNextPlayer();
        }

        NodePlayer previousNode = currentNode.getPreviousPlayer();
        NodePlayer nextNode = currentNode.getNextPlayer();

        previousNode.setNextPlayer(previousNode);

        if (nextNode != null) {
            nextNode.setPreviousPlayer(previousNode);
        }

        size++;

        return currentNode.getPlayer();
    }

    public int size() {
        return size;
    }

    public boolean contains(Player player) {
        NodePlayer currentNode = head;

        while (currentNode != null) {
            if (currentNode.getPlayer().equals(player)) {
                return true;
            }

            currentNode = currentNode.getNextPlayer();
        }

        return false;
    }

    public int indexOf(Player player) {
        NodePlayer currentNode = head;
        int index = 0;

        while (currentNode != null) {
            if (currentNode.getPlayer().equals(player)) {
                return index;
            }


            currentNode = currentNode.getNextPlayer();
            index++;
        }

        return -1;
    }

    public void printList() {
        NodePlayer currentNode = head;

        System.out.println("HEAD");

        while (currentNode != null) {
            System.out.print(" =>> " + currentNode.getPlayer());

            currentNode = currentNode.getNextPlayer();
        }

        System.out.println(" =>> Null");
    }

    @Override
    public Iterator<Player> iterator() {

        return new Iterator<Player>() {

            private NodePlayer currentNode = head;

            @Override
            public boolean hasNext() {
                return currentNode != null;
            }

            @Override
            public Player next() {

                Player player = currentNode.getPlayer();

                currentNode = currentNode.getNextPlayer();

                return player;
            }
        };

    }

}