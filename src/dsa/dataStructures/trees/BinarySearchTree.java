package dsa.dataStructures.trees;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BinarySearchTree {
    static class Node {
        int val;
        Node left, right;

        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(3);
        root.right = new Node(10);
        root.left.left = new Node(1);
        root.right.right = new Node(6);

        Node result = searchBST(root, 6);
    }

    static Node searchBST(Node root, int val){
        if(root == null || root.val == val)return root;
        if(val < root.val)return searchBST(root.left, val);
        else return searchBST(root.right, val);
    }

    static Node insertIntoBST(Node root, int val){
        if(root == null)return new Node(val);
        if(val < root.val) root.left = insertIntoBST(root.left, val);
        else root.right = insertIntoBST(root.right, val);

        return root;
    }

    static boolean validateBST(Node root){
        return validate(root, Integer.MAX_VALUE, Integer.MIN_VALUE);
    }

    static boolean validate(Node root, int max, int min){
        if(root == null){
            return true;
        }

        if(root.val >= max || root.val <= min)return false;

        return validate(root.left, root.val, min) && validate(root.right, max, root.val);
    }

    // kth smallest element in BST
    static int kthSmallest(Node root, int k){
        List<Integer> arr = new ArrayList<>();
        inorder(root, arr);
        return arr.get(k-1);
    }

    static void inorder(Node root, List<Integer> arr){
        if(root == null)return;
        inorder(root.left, arr);
        arr.add(root.val);
        inorder(root.right, arr);
    }
    // Note: for kth largest element just return arr.get(n-k)
    // Inorder successor: just traverse inorder and put all elements in a list and next one is ans

    static Node lowestCommonAncesstor(Node root, Node p, Node q){

        if(root == null)return null;

        if(p.val < root.val && q.val < root.val){
            return lowestCommonAncesstor(root.left, p, q);
        }

        if(p.val > root.val && q.val > root.val){
            return lowestCommonAncesstor(root.right, p, q);
        }

        return root;
    }

    static Node sortedArrayToBST(int[] arr){
        return buildBST(arr, 0, arr.length-1);
    }

    static Node buildBST(int[] arr, int left, int right){
        if(left > right) return null;

        int mid = right-left/2;
        Node root = new Node(arr[mid]);

        root.left = buildBST(arr, left, mid-1);
        root.right = buildBST(arr, mid+1, right);

        return root;
    }

    static  int sum = 0;
    static int rangeSum(Node root, int max, int min){
        sum = 0;
        bfsRangeSum(root, max, min);
        return sum;
    }

    static  void bfsRangeSum(Node root, int max, int min){
        if(root == null) return;
        if(root.val <= max && root.val >= min) sum += root.val;
        bfsRangeSum(root.left, max, min);
        bfsRangeSum(root.right, max, min);
    }

    static List<Integer> twoSum(Node root, int k){
        List<Integer> list = new ArrayList<>();
        Set<Integer> st = new HashSet<>();
        bfsTwoSum(root, list, st, k);
        return list;
    }

    static void bfsTwoSum(Node root, List<Integer> list, Set<Integer> st, int k){
        if(root == null) return;
        if(st.contains(k - root.val)){
            list.add(root.val);
            list.add(k-root.val);
        }else{
            st.add(root.val);
        }

        bfsTwoSum(root.left, list, st, k);
        bfsTwoSum(root.right, list, st, k);
    }
}






















