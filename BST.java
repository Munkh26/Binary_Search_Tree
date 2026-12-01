class BST {
    private Node root;

    public BST()
    {
         root = null;
    }


    public BST(int value)
    {
         root = new Node(value);
    }


    void insert(int key){
        insertRecur(key, root);
    }

    private void insertRecur(int key, Node root) {
        if (key == root.key) {

        }
        else if (root.left != null && key < root.key) {
            insertRecur(key, root.left);
        }
        else if (key < root.key) {
            root.left = new Node(key);
        }
        else if (root.right != null && key > root.key) {
            insertRecur(key, root.right);
        }
        else if (key > root.key) {
            root.right = new Node(key);
        }

    }

    boolean search(int key, Node root){
        searcHelper(key, root)
    }

    boolean searchHelper(int key Node root) {
        if (root.left != null && key < root.key) {
            searchHelper(key, root.left);
        }
        if (root.right != null && key > root.key) {
            searchHelper(key, root.right);
        }

        if (key == root.key) {
            return true;
        } else {
            return false;
        }

    }

    public void remove(int key){
        if (root == null) {

        }

        if (key < root.key && root.left != null) {
            root = root.left;
            remove(key);
        }

        if (key > root.key && root.right != null) {
            root = root.right;
            remove(key);
        }

        if (root.key == key) {
            if (root.right == null && root.left != null) {
                root = root.left;
                remove(key);
            }
            else if (root.left == null && root.right != null) {
                root = root.right;
                remove(key);
            }
            else if (root.right != null) {
                root = root.right;
                remove(key);
            }
        }


    }

    //public String toString(){
        
    //}

    public static void main(String[] args) {
        BST test = new BST(10);
        test.insert(3);
        System.out.println(test.search(3));

    }

}
