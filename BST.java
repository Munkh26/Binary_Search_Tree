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
        else if (key < root.key) {
            root.right = new Node(key);
        }

    }

    //boolean search(int key){

    //}

    //int remove(int key){

    //}

    //public String toString(){
        
    //}

    public static void main(String[] args) {
        BST test = new BST(10);
        test.insert(3);
    }

}
