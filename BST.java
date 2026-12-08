//Name: Munkhsoyombo Munkhbat
//Date: 12/08/2026
//Descrpition: Binary Search Tree with methods that insert, remove, and search nodes. Also has toString.

import java.util.ArrayList;

class BST {

    private Node root;

    public BST() {
        root = null;
    }

    public BST(int value) {
        root = new Node(value);
    }

    //Pre-condition: BST is intialzied
    //Post-condition: It adds a integer into the binary tree in order 
    public void insert(int key) {
        root = insertRecur(key, root);
    }

    //Pre-condition: BST is intialzied
    //Post-condition: It adds a integer into the binary tree in order 
    private Node insertRecur(int key, Node node) {
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insertRecur(key, node.left);
        }

        if (key > node.key) {
            node.right = insertRecur(key, node.right);  
        } 

        return node;

    }

    //Pre-condition: BST is intialized
    //Post-condition: returns a boolean. True if the key is found in the tree, false otherwise.
    boolean search(int key) {
        return searchHelper(key, root);
    }

    //Pre-condition: BST is intialized
    //Post-condition: returns a boolean. True if the key is found in the tree, false otherwise.
    private boolean searchHelper(int key, Node node) {
        if (node == null) {
            return false;
        }
        boolean left = false;
        boolean right = false;
        if (node.left != null && key < node.key) {
            left = searchHelper(key, node.left);
        }
        if (node.right != null && key > node.key) {
            right = searchHelper(key, node.right);
        }
        if (key == node.key) {
           return true;
        } 
        else {
          return left || right;
        }

    }

    //Pre-condition: BST is intialzied
    //Post-condition: It removes the key value from the tree. The tree is still kept in order
    public void remove(int key) {
        root = removeHelper(key, root);
    }

    //Pre-condition: BST is intialzied
    //Post-condition: It removes the key value from the tree. The tree is still kept in order
    private Node removeHelper(int key, Node node) {
        if (node == null) {
            return null;
        }
        if (key < node.key && node.left != null) {
            node.left = removeHelper(key, node.left);
        }
        else if (key > node.key && node.right != null) {
            node.right = removeHelper(key, node.right);
        }
        else if (key == node.key){
            if (node.left == null && node.right == null) {
                return null;
            }
            else if (node.right == null) {
                return node.left;
            }
            else if (node.left == null) {
                return node.right;
            }
            else {
                Node successor = rightSmallest(node.right);
                node.key = successor.key;
                node.right = removeHelper(successor.key, node.right);
            }
        }
        return node;
    }

    //Pre-condition: The node in the parameter needs to be the valid.
    //Post-condition: Finds and returns the smallest node to the left of the given node
    private Node rightSmallest(Node node) {
        Node smallest;
        if (node.left != null) {
            smallest = rightSmallest(node.left);
        }
        else {
            return node;
        }
        return smallest;

    } 

    //Pre-condition: BST is intialized
    //Post-condition: Returns a string that prints the tree values from left to right of the same depth. Once all the values in the same depth is done, it moves down a depth and repeats until it reaches the root. 
    public String toString(){
        ArrayList<ArrayList<Integer>> outcome = new ArrayList<>();
        toStringHelper(root,0, outcome);
        String output = "";

        for (int i = 0; i < outcome.size(); i ++) {
            output = "";
            for(int j = 0; j < outcome.get(i).size(); j ++) {
                output += "[" + outcome.get(i).get(j) + "] ";
            }
            System.out.println(output);
        }
        return null;
    }

    //Pre-condition: BST is intialized
    //Post-condition: Returns a string that prints the tree values from left to right of the same depth. Once all the values in the same depth is done, it moves down a depth and repeats until it reaches the root.
    private void toStringHelper(Node n, int depth, ArrayList<ArrayList<Integer>> out) {
        if (n != null) {
            if (depth == out.size()) {
                out.add(new ArrayList<Integer>());
            }
            out.get(depth).add(n.key);
            toStringHelper(n.left, depth+1, out);
            toStringHelper(n.right, depth+1, out);
        }

    }

    //Testing the methods
    public static void main(String[] args) {
        BST test = new BST(10);
        test.insert(4);
        test.insert(15);
        test.insert(18);
        test.insert(2);
        test.insert(3);
        test.insert(7);
        test.insert(14);
        test.insert(12);
        test.insert(12);
        test.insert(5);
        test.remove(4);
        test.remove(14);
        test.insert(14);
        test.insert(8);
        test.remove(3);
        System.out.println(test.search(8));
        System.out.println(test.search(1));
        test.toString();
        test.printTree();


    }

    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and recursively check for left sub tree and right sub tree
        if (root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key) && isBSTOrNot(root.right, root.key, maxValue)) {
            return true;
        }
        return false;
    }

    // please use the following pieces of code to display your tree in a more easy to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p) {
        if (p == null) {
            return;
        }

        showTrunks(p.prev);
        System.out.print(p.str);
    }

    public void printTree() {
        printTree(root, null, false);
    }

    private void printTree(Node root, Trunk prev, boolean isLeft) {
        if (root == null) {
            return;
        }

        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);

        printTree(root.right, trunk, true);

        if (prev == null) {
            trunk.str = "———";
        } else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        } else {
            trunk.str = "`———";
            prev.str = prev_str;
        }

        showTrunks(trunk);
        System.out.println(" " + root.key);

        if (prev != null) {
            prev.str = prev_str;
        }
        trunk.str = "   |";

        printTree(root.left, trunk, false);
    }

}
