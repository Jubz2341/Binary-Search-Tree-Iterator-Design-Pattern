 public class Driver {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(new StudentRecord("Charles", "Johnson", "EE", 1));
        bst.insert(new StudentRecord("Emma", "White", "ME", 8));
        bst.insert(new StudentRecord("Mateo", "Aranda", "CS", 6));
        bst.insert(new StudentRecord("Dennis", "Anthony", "EE", 5));
        bst.insert(new StudentRecord("Tommy", "Jones", "ME", 4));
        bst.insert(new StudentRecord("Camilla", "Levico", "ME", 2));
        bst.insert(new StudentRecord("Levin", "Fox", "CE", 7));


        System.out.println("\nPreorder Traversal:");
        bst.print(bst.preOrderIterator());

        System.out.println("\nInorder Traversal:");
        bst.print(bst.inOrderIterator());

        System.out.println("\nPostorder Traversal:");
        bst.print(bst.postOrderIterator());
    }
}