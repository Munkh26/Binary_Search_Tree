
class BST {

    private Node root;

    public BST() {
        root = null;
    }

    public BST(int value) {
        root = new Node(value);
    }

    void insert(int key) {
        insertRecur(key, root);
    }

    private void insertRecur(int key, Node root) {
        if (key == root.key) {

        } 
        else if (key < root.key) {
            if (root.left == null) {
                root.left = new Node(key);
            }
            else {
                insertRecur(key, root.left);
            }
        }

        else if (key > root.key) {
            if (root.right == null) {
                root.right = new Node(key);
            }
            else {
                insertRecur(key, root.right);
            }  
        } 

    }

    boolean search(int key) {
        return searchHelper(key, root);
    }

    private boolean searchHelper(int key, Node root) {
        boolean left = false;
        boolean right = false;
        if (root.left != null && key < root.key) {
            left = searchHelper(key, root.left);
        }
        if (root.right != null && key > root.key) {
            right = searchHelper(key, root.right);
        }
        if (key == root.key) {
           return true;
        } 
        else {
          return left || right;
        }

    }

    public void remove(int key) {
        removeHelper(key, root, root);
    }

    private void removeHelper(int key, Node curr, Node prev) {
        if (search(key) == true) {
            //if (curr.key == key && curr.left != null && curr.right != null) {

            //}


            if (curr.left != null && key < curr.key && prev.key != key) {
                removeHelper(key, curr.left, curr);
            }
            if (curr.left != null && prev.key == key) {
                removeHelper(key, curr.left, prev);
            }
            if (curr.left == null && prev.key == key) {
                curr.left = prev.left;
                prev.left = null;
            }

            if (curr.right != null && key > curr.key && prev.key != key) {
                removeHelper(key, curr.right, curr);
            }

            if (curr.key == key && curr.left != null && curr.right != null) {
                if (key != prev.key) {
                    removeHelper(key, curr.right, curr);
                }
            }

            if (curr.left == null && curr.right != null && prev.key != key) {
                if (key < prev.key) {
                    prev.left = curr.right;
            }
                if (key > prev.key) {
                    prev.right = curr.right;
                }
            }

            if (curr.left != null && curr.right == null && prev.key != key) {
                if (key < prev.key) {
                    prev.left = curr.left;
            }
                if (key > prev.key) {
                    prev.right = curr.left;
                }
            }

            if (curr.key == key && curr.left == null && curr.right == null && prev.key != key) {
                if (key < prev.key) {
                    prev.left = null;
                }
                if (key > prev.key) {
                    prev.right = null;
                }
            }
        }
    }

    //public String toString(){
    //}
    public static void main(String[] args) {
        BST test = new BST(10);
        test.insert(3);
        test.insert(15);
        test.insert(18);
        test.insert(2);
        test.insert(7);
        test.insert(13);
        test.insert(12);
        test.insert(5);
        test.remove(13);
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
