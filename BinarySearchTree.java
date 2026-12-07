import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BinarySearchTree {

    private TreeNode root;

    // Insert using studentId as key
    public void insert(StudentRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("record cannot be null");
        }
        root = insertRecursive(root, record);
    }

    private TreeNode insertRecursive(TreeNode node, StudentRecord record) {
        if (node == null) {
            return new TreeNode(record);
        }

        int key = record.getStudentId();
        int nodeKey = node.value.getStudentId();

        if (key < nodeKey) {
            node.left = insertRecursive(node.left, record);
        } else if (key > nodeKey) {
            node.right = insertRecursive(node.right, record);
        } else {
            node.value = record;
        }
        return node;
    }
   //Return iterator that traverses nodes in pre-order.
    public Iterator<StudentRecord> preOrderIterator() {
        return new PreOrderIterator(root);
    }
    //Return iterator that traverses nodes in-order.
    public Iterator<StudentRecord> inOrderIterator() {
        return new InOrderIterator(root);
    }
    //Return iterator that traverses nodes in post-order.
    public Iterator<StudentRecord> postOrderIterator() {
        return new PostOrderIterator(root);
    }

    // Print any traversal
    public void print(Iterator<StudentRecord> iterator) {
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Pre-order iterator implemented with a stack (node, left, right)
    private static class PreOrderIterator implements Iterator<StudentRecord> {
        private final Stack<TreeNode> stack = new Stack<>();

        PreOrderIterator(TreeNode root) {
            if (root != null) {
                stack.push(root);
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public StudentRecord next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            TreeNode node = stack.pop();
            // push right first so left is processed first
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }

            return node.value;
        }
    }

   // In-order iterator implemented with a stack (left, node, right)
    private static class InOrderIterator implements Iterator<StudentRecord> {
        private final Stack<TreeNode> stack = new Stack<>();
        private TreeNode current;

        InOrderIterator(TreeNode root) {
            current = root;
        }

        @Override
        public boolean hasNext() {
            return current != null || !stack.isEmpty();
        }

        @Override
        public StudentRecord next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            // Go left
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            //After visiting a node, move to the right
            TreeNode node = stack.pop();
            current = node.right;
            return node.value;
        }
    }

    // Post-order iterator implemented with a single stack (left, right, node)
    private static class PostOrderIterator implements Iterator<StudentRecord> {
        private final Stack<TreeNode> stack = new Stack<>();
        
         PostOrderIterator(TreeNode root) {
        if (root != null) {
            Stack<TreeNode> temp = new Stack<>();
            temp.push(root);

            // Fill stack
            while (!temp.isEmpty()) {
                TreeNode node = temp.pop();
                stack.push(node); // stack will end up in reverse

                if (node.left != null) {
                    temp.push(node.left);
                }
                if (node.right != null) {
                    temp.push(node.right);
                }
            }
        }
    }

    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    @Override
    public StudentRecord next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return stack.pop().value;
       }
    }
}


