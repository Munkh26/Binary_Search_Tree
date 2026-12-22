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

    //Pre-condition: BST is initialized
    //Post-condition: It adds a integer into the binary tree in order 
    public void insert(int key) {
        root = insertRecur(key, root, null);
    }



    //Pre-condition: BST is initialized
    //Post-condition: It adds a integer into the binary tree in order 
    private Node insertRecur(int key, Node node, Node prev) {
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insertRecur(key, node.left, node);
        }

        if (key > node.key) {
            node.right = insertRecur(key, node.right, node);  
        } 
        
        return rebalance(node, null);

    }

    //Pre-condition: BST is initialized
    //Post-condition: returns a boolean. True if the key is found in the tree, false otherwise.
    boolean search(int key) {
        return searchHelper(key, root);
    }

    //Pre-condition: BST is initialized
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

    //Pre-condition: BST is initialized
    //Post-condition: It removes the key value from the tree. The tree is still kept in order
    public void remove(int key) {
        root = removeHelper(key, root, root);
    }

    //Pre-condition: BST is initialized
    //Post-condition: It removes the key value from the tree. The tree is still kept in order
    private Node removeHelper(int key, Node node, Node prev) {
        if (node == null) {
            return rebalance(null, prev);
        }
        if (key < node.key && node.left != null) {
            node.left = removeHelper(key, node.left, node);
        }
        else if (key > node.key && node.right != null) {
            node.right = removeHelper(key, node.right, node);
        }
        else if (key == node.key){
            if (node.left == null && node.right == null) {
                return rebalance(null, prev);
            }
            else if (node.right == null) {
                return rebalance(node.left, prev);
            }
            else if (node.left == null) {
                return rebalance(node.right, prev);
            }
            else {
                Node successor = rightSmallest(node.right);
                node.key = successor.key;
                node.right = removeHelper(successor.key, node.right, node);
            }
        }
        return rebalance(node, prev);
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

    // Pre-condition: BST is initialized
    // Post-condition: Returns a String with each depth level on its own line, values separated by ", ".
    public String toString(){
        ArrayList<ArrayList<Integer>> outcome = new ArrayList<>();
        toStringHelper(root,0, outcome);
        String result = "";
        // To build the string together
        for (int i = 0; i < outcome.size(); i++) {
            String levelLine = "";
            for (int j = 0; j < outcome.get(i).size(); j++) {
                levelLine += outcome.get(i).get(j);
                if (j < outcome.get(i).size() - 1) {
                    levelLine += ", ";
                }
            }
            result += levelLine;
            if (i < outcome.size() - 1) {
                result += "\n";
            }
        }
        return result;

    }

    // Pre-condition: BST is initialized; depth >= 0; out is non-null.
    // Post-condition: Populates out so each depth level holds its node keys from left to right.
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


    // rotates the tree such that the subRoot is replaced with it's right child with subRoot becoming the left child of the new subRoot. prev now points to the new subRoot.
    private void rotateLeft(Node subRoot, Node prev) {
        if (subRoot != null && subRoot.right != null && (prev == null || subRoot == prev || prev.left == subRoot || prev.right == subRoot)) {
            Node branch = subRoot.right;
            Node replaceNode = branch.left;
            subRoot.right = replaceNode;
            branch.left = subRoot;

            if (prev == subRoot || prev == null) {
                root = branch;
            }
            else if (prev.right == subRoot) {
                prev.right = branch;
            }
            else if (prev.left == subRoot) {
                prev.left = branch;
            }
            
        }
    }

    

    // rotates the tree such that the subRoot is replaced with it's left child with subRoot becoming the right child of the new subRoot. prev now points to the new subRoot.
    private void rotateRight(Node subRoot, Node prev) {
        if (subRoot != null && subRoot.left != null && (prev == null || subRoot == prev || prev.left == subRoot || prev.right == subRoot)) {
            Node branch = subRoot.left;
            Node replaceNode = branch.right;
            subRoot.left = replaceNode;
            branch.right = subRoot;

            if (prev == null || prev == subRoot) {
                root = branch;
            }
            else if (prev.right == subRoot) {
                prev.right = branch;
            }
            else if (prev.left == subRoot) {
                prev.left = branch;
            }
        }
    }


    public Node getRoot() {
        return root;
    }

    private Node rebalance(Node node, Node prev) {
        if (node != null && balance(node) == 0) {
            return node;
        }
        else if (node != null && balance(node) >= 2) {
            if (balance(node.left) == 1) {
                System.out.println("It runs");
                Node re = node.left;
                rotateRight(node, null);
                return re;
            }
            if (balance(node.left) == -1) {
                rotateLeft(node.left, node);
                Node re = node.left;
                rotateRight(node, node);
                return re;
            }
            if (balance(node.left) == 0 && prev != null) {
                Node re = node.left; 
                rotateRight(node, null);
                return re;
            }
        }

        else if (node != null && balance(node) <= -2) {
            if (balance(node.right) == -1) {
                Node re = node.right;
                rotateLeft(node, node);
                return re;
            }
            if (balance(node.right) == 1) {
                rotateRight(node.right, node);
                Node re = node.right;
                rotateLeft(node, node);
                return re;
            } 
            if (balance(node.right) == 0 && prev != null) {
                Node re = node.right; 
                rotateLeft(node, null);
                return re;
            }
        }
        return node;

    }


    //Pre-condition: BST is initialized
    //Post-condition: returns the height of the longest path to a leaf
    // returns the height of the node 
    /*Please note*** We defined height as "the number of vertices below the input node in the longest path to a leaf" which is the more mathematical definition. However for figuring out the balance of our tree it will be a lot easier to define height as "the number of nodes (including the input node) in the longest path from the node to a leaf". I recommend coding this using the latter definition. */
    private int height(Node node){
        if (node == null) {
            return 0;
        }
        int left = 1;
        int right = 1;
        if (node.left != null) {
            left += height(node.left);
        }
        if (node.right != null) {
            right += height(node.right);
        }
        if (left >= right) {
            return left;
        }
        else {
            return right;
        }
    }

    //returns the balance at the specified node
    // Pre-condition: BST is initialized
    // Post-condition: Returns the balance at that node
    private int balance(Node node){
        return height(node.left) - height(node.right);
    }



    //Testing the methods
    public static void main(String[] args) {
        BST test = new BST(10);

        // Insert tests
        //test.insert(4);
        test.insert(15);
        test.insert(18);
        test.insert(2);
        //test.insert(5);
        //test.insert(6);
        //test.insert(3);
        test.insert(1);
        //test.insert(7);
        //test.insert(14);
        //test.insert(12);
      
        //test.insert(8);
        //test.insert(9);
        //test.insert(17);
        test.insert(19);
        //test.insert(20);
        //test.insert(21);
        //test.insert(1);

        // Remove test cases
        //test.remove(15);
        test.remove(19);
        test.remove(18);
        test.remove(1);
        //test.remove(12);
        //test.remove(8);
        //test.remove(2);
        //test.remove(4);
        //test.remove(10);
        
        // Rotate Tests
        //test.rotateRight(test.getRoot(), null);
        //test.rotateRight(test.getRoot().left, test.getRoot());
        //test.rotateLeft(test.getRoot().right.right, test.getRoot().right);
        
        // Test case for toString
        //System.out.println(test.toString());

        // Test cases for balance
        //System.out.println("Balance at this node is: " + test.balance(test.getRoot().left.right));
        //System.out.println("Balance at this node is: " + test.balance(test.getRoot().left.left));
        //System.out.println("Balance at this node is: " + test.balance(test.getRoot()));
        //System.out.println("Balance at this node is: " + test.balance(test.getRoot().left));

        // Test case for height
        //System.out.println("Height of the tree: " + test.height(test.getRoot()));


        // Test case for search
        //System.out.println("8 is found in the tree? " + test.search(8));
        //System.out.println("1 is found in the tree? " + test.search(1));
        //System.out.println("0 is found in the tree? " + test.search(0));
        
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
