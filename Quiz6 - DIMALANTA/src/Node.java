public class Node {
    private int data;
    private Node left;
    private Node right;

    public Node(int data)
    {
        this.data = data;
    }


    public void insert(int value)
    {
        if (value == data)
        {
            return;
        }

        if (value < data)
        {
            if (left == null)
            {
                left = new Node(value);
            }
            else
            {
                left.insert(value);
            }
        }
        else
        {
            if (right == null)
            {
                right = new Node(value);
            }
            else
            {
                right.insert(value);
            }
        }
    }

    public void traverseInOrder()
    {
        if (left != null)
        {
            left.traverseInOrder();
        }

        System.out.println("Data: " + data);

        if (right != null)
        {
            right.traverseInOrder();
        }
    }

    public void traverseInOrderDescending()
    {
        if (right != null)
        {
            right.traverseInOrderDescending();
        }

        System.out.println("Data: " + data);

        if (left != null)
        {
            left.traverseInOrderDescending();
        }
    }

    public int getData()
    {
        return data;
    }

    public Node getLeft()
    {
        return left;
    }

    public Node getRight()
    {
        return right;
    }

    @Override
    public String toString() {
        return "Node{data=" + data + "}";
    }
}

