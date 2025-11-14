import java.util.Scanner;

class Node {
    int value;
    Node left, right;

    public Node(int value) {
        this.value = value;
        left = right = null;
    }
}

class BinaryTree {
    Node root;

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }

        if (value < root.value)
            root.left = insertRec(root.left, value);
        else
            root.right = insertRec(root.right, value);

        return root;
    }

    public void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.value + " ");
            inOrder(root.right);
        }
    }

    public void preOrder(Node root) {
        if (root != null) {
            System.out.print(root.value + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    public void postOrder(Node root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.value + " ");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Árbol Wizard ===");
        System.out.println("Ingresa números para construir el árbol.");
        System.out.println("Escribe 'x' para terminar.\n");

        while (true) {
            System.out.print("Número: ");
            String input = sc.next();

            if (input.equalsIgnoreCase("x")) break;

            try {
                int num = Integer.parseInt(input);
                tree.insert(num);
            } catch (Exception e) {
                System.out.println("Valor inválido, intenta de nuevo.");
            }
        }

        System.out.println("\nÁrbol en INORDEN:");
        tree.inOrder(tree.root);

        System.out.println("\nÁrbol en PREORDEN:");
        tree.preOrder(tree.root);

        System.out.println("\nÁrbol en POSTORDEN:");
        tree.postOrder(tree.root);

        System.out.println("\n\nÁrbol generado con éxito.");
    }
}
