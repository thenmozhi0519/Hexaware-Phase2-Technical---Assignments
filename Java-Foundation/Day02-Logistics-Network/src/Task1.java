class Node {
    String code;
    Node left;
    Node right;

    Node(String code) {
        this.code = code;
        left = null;
        right = null;
    }
}

public class Task1 {

    static Node insert(Node root, String code) {
        if (root == null) {
            return new Node(code);
        }
        if (code.compareTo(root.code) < 0) {
            root.left = insert(root.left, code);
        } else if (code.compareTo(root.code) > 0) {
            root.right = insert(root.right, code);
        }
        return root;
    }

    static boolean search(Node root, String code) {
        Node current = root;
        while (current != null) {
            if (code.equals(current.code)) {
                return true;
            } else if (code.compareTo(current.code) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    static int searchSteps(Node root, String code) {
        int steps = 0;
        Node current = root;
        while (current != null) {
            steps++;
            if (code.equals(current.code)) {
                return steps;
            } else if (code.compareTo(current.code) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return steps;
    }

    static int height(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        if (leftHeight > rightHeight) {
            return leftHeight + 1;
        } else {
            return rightHeight + 1;
        }
    }

    public static void main(String[] args) {

        String[] mixedOrder  = {"HYD", "CHE", "MUM", "BLR", "DEL", "KOL", "PUN", "AHM", "JAI", "LKO"};
        String[] sortedOrder = {"AHM", "BLR", "CHE", "DEL", "HYD", "JAI", "KOL", "LKO", "MUM", "PUN"};

        Node mixedTree = null;
        for (int i = 0; i < mixedOrder.length; i++) {
            mixedTree = insert(mixedTree, mixedOrder[i]);
        }

        Node sortedTree = null;
        for (int i = 0; i < sortedOrder.length; i++) {
            sortedTree = insert(sortedTree, sortedOrder[i]);
        }

        System.out.println("Insertion order (mixed)  : HYD CHE MUM BLR DEL KOL PUN AHM JAI LKO");
        System.out.println("Height of tree (mixed)   : " + height(mixedTree));
        System.out.println("Steps to find PUN        : " + searchSteps(mixedTree, "PUN"));
        System.out.println();

        System.out.println("Insertion order (sorted) : AHM BLR CHE DEL HYD JAI KOL LKO MUM PUN");
        System.out.println("Height of tree (sorted)  : " + height(sortedTree));
        System.out.println("Steps to find PUN        : " + searchSteps(sortedTree, "PUN"));
        System.out.println();

        System.out.println("Search KOL : " + search(mixedTree, "KOL"));
        System.out.println("Search GOA : " + search(mixedTree, "GOA"));
    }
}
