package dsa.dataStructures.trees;

import java.util.LinkedList;
import java.util.Queue;


public class BinaryTree {
    static  class Node {
        int val;
        Node left;
        Node right;

        Node(int val){
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node first = new Node(2);
        Node second = new Node(3);
        Node third = new Node(4);
        Node fourth = new Node(5);
        Node fifth = new Node(6);
        root.left = first;
        root.right = second; 
        first.left = third;
        first.right = fourth;
        third.left = fifth;
    }

    static void preorder(Node root){
        if(root == null) return;
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }

    static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }

    static void postorder(Node root){
        if(root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.err.println(root.val);
    }

    static void levelOrder(Node root){
        if(root == null)return;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            Node top = q.poll();
            System.err.print(top.val + " ");
            if(top.left != null)q.offer(top.left);
            if(top.right != null)q.offer(top.right);
        }
    }

    static void levelOrderLevelByLevel(Node root){
        if(root == null) return ;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            for(int i=0; i<n; i++){
                Node top = q.poll();
                System.err.print(top.val + " ");
                if(top.left != null)q.offer(top.left);
                if(top.right != null)q.offer(top.right);
            }
            System.err.println();
        } 
    }

    static int maxDepth(Node root){
        if(root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    static int minDepth(Node root){
        if(root == null) return 0;
        if(root.left == null) return minDepth(root.right);
        if(root.right == null) return  minDepth(root.left);
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }

    static int dia = 0;
    static int diameter(Node root){
        dia = 0;
        height(root);
        return dia;
    }

    static int height(Node root){
        if(root == null) return 0;
        int left = height(root.left);
        int right = height(root.right);
        dia = Math.max(dia, 1 + left + right);
        return 1 + Math.max(left, right);
    }

    static boolean isBalanced = true;
    static boolean isBalanced(Node root){
        isBalanced = true;
        balancedHelper(root);
        return isBalanced;
    }

    static int balancedHelper(Node root){
        if(root == null) return 0;
        int left = balancedHelper(root.left);
        int right = balancedHelper(root.right);
        if(Math.abs(left - right) > 1) isBalanced = false;
        return  1 + Math.max(left, right);
    }

    boolean isSameTree(Node p, Node q){
        if(p== null && q == null)return true;
        if(p == null || q == null)return false;
        if(p.val != q.val) return  false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    boolean isMirrorTree(Node p, Node q){
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;
        if(p.val != q.val)return false;
        return isMirrorTree(p.right, q.left) && isMirrorTree(p.left, q.right);
     }

     static boolean ans = false;
     boolean targetSum(Node root, int targetSum){
        int sum = 0;
        ans = false;
        helperTargetSum(root, targetSum, sum);
        return ans;
     }

     static void helperTargetSum(Node root, int targetSum, int sum){
        if(root == null) return;
        sum += root.val;
        if(root.left == null && root.right == null) {
            if(sum == targetSum) ans = true;
            return;
        }
        helperTargetSum(root.left, targetSum, sum+root.val);
        helperTargetSum(root.right, targetSum, sum+root.val);
     }

     // without using global variable
    static boolean hasPathSum(Node root, int targetSum){
        if(root == null) return false;

        if(root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        int remaining = targetSum - root.val;

        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }

    static void invertTree(Node root){
         if(root == null) return;
         Node temp = root.left;
         root.left = root.right;
         root.right = temp;
         invertTree(root.left);
         invertTree(root.right);
    }

    static Node lca(Node root, Node p, Node q){
         if(root == null)return null;
         if(root == p || root == q) return root;

         Node left = lca(root.left, p, q);
         Node right = lca(root.right, p, q);

         if(left != null && right != null) return root;

         return left != null ? left : right;


    }

}


