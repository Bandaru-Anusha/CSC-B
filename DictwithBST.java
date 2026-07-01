
import java.util.*;

class DictwithBST<K extends Comparable<K>, V> {
    class Node {
        K key;
        V value;
        Node left, right;

        Node() {}

        Node(Node left, K key, V value, Node right) {
            this.left = left;
            this.right = right;
            this.key = key;
            this.value = value;
        }
    }

    Node root;        
    int noofentries;  
    public void insert(K key, V value) {
        if (root == null) {
            root = new Node(null, key, value, null);
            noofentries++;
        } else {
            insertRec(root, key, value);
        }
    }

    public void insertRec(Node root, K key, V value) {
        if (key.compareTo(root.key) < 0) {
            if (root.left == null) {
                root.left = new Node(null, key, value, null);
                noofentries++;
            } else {
                insertRec(root.left, key, value);
            }
        } else if (key.compareTo(root.key) > 0) {
            if (root.right == null) {
                root.right = new Node(null, key, value, null);
                noofentries++;
            } else {
                insertRec(root.right, key, value);
            }
        }
    }

    public void inordertraversal() {
        inordertraversal(root);
    }

    public void inordertraversal(Node root) {
        if (root != null) {
            inordertraversal(root.left);
            System.out.println(root.key + " " + root.value);
            inordertraversal(root.right);
        }
    }

    public void preordertraversal() {
        preordertraversal(root);
    }

    public void preordertraversal(Node root) {
        if (root != null) {
            System.out.println(root.key + " " + root.value);
            preordertraversal(root.left);
            preordertraversal(root.right);
        }
    }

    public void postordertraversal() {
        postordertraversal(root);
    }

    public void postordertraversal(Node root) {
        if (root != null) {
            postordertraversal(root.left);
            postordertraversal(root.right);
            System.out.println(root.key + " " + root.value);
        }
    }

    public int size() {
        return noofentries;
    }

    public boolean isEmpty() {
        return root == null;
    }
}



class BSTDict {
    public static void main(String args[]) {
        DictwithBST<String, Double> dict1 = new DictwithBST<>();

        dict1.insert("Aashritha", 9.8);
        dict1.insert("Bhanuja", 9.5);
        dict1.insert("Poojitha", 9.7);
        dict1.insert("Kaira", 8.0);
        dict1.insert("Karan", 7.0);
        dict1.insert("Mohith", 7.2);

        System.out.println("Inorder Traversal:");
        dict1.inordertraversal();

        System.out.println("Preorder Traversal:");
        dict1.preordertraversal();

        System.out.println("Postorder Traversal:");
        dict1.postordertraversal();
    }
}


