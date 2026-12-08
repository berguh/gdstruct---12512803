public static void main(String [] args){

    Tree tree = new Tree();

    tree.insert(67);
    tree.insert(89);
    tree.insert(76);
    tree.insert(999);
    tree.insert(444);
    tree.insert(677);
    tree.insert(15);
    tree.insert(69);
    tree.insert(-6);
    tree.insert(7);

    System.out.println("In order (smallest to biggest):");
    tree.traverseInOrder();

    System.out.println("\nMin: " + tree.getMin());
    System.out.println("Max: " + tree.getMax());

    System.out.println("\nIn order descending (biggest to smallest):");
    tree.traverseInOrderDescending();
}

