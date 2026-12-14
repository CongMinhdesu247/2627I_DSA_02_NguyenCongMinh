import java.io.*;
import java.util.*;

public class Solution {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) {
            return;
        }
        int n = scan.nextInt();
        Node root = null;
        for (int i = 0; i < n; i++) {
            if (scan.hasNextInt()) {
                root = insert(root, scan.nextInt());
            }
        }
        if (scan.hasNextInt()) {
            int val = scan.nextInt();
            root = insert(root, val);
        }
        scan.close();
        preOrder(root);
    }
}