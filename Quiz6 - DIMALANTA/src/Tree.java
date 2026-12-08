public class Tree {

    private Node root;

    public void insert(int value)
    {
        if (root == null)
        {
            root = new Node(value);
        }
        else
        {
            root.insert(value);
        }
    }

    public void traverseInOrder()
    {
        if (root != null)
        {
            root.traverseInOrder();
        }
    }

    public void traverseInOrderDescending()
    {
        if (root != null)
        {
            root.traverseInOrderDescending();
        }
    }

    public int getMin()
    {
        Node current = root;

        while (current.getLeft() != null)
        {
            current = current.getLeft();
        }

        return current.getData();
    }

    public int getMax()
    {
        Node current = root;

        while (current.getRight() != null)
        {
            current = current.getRight();
        }

        return current.getData();
    }
}
