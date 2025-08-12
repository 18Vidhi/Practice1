import java.util.*;
class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        value = val;
    }
}
public class BinarySearchTree {

    public void inOrder(TreeNode root){ 
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.value + " ");
        inOrder(root.right);

    }
    public void PreOrder(TreeNode root){
        if(root == null){
            return;
        }
        System.out.print(root.value + " ");
        PreOrder(root.left);
        PreOrder(root.right);
    }
    public void postOrder(TreeNode root){
        if(root == null){
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.value + " ");

    }

    //Insertion Of Value
    public TreeNode insertBST(TreeNode root, int value){
        if(root == null){
            return new TreeNode(value);
        }
        if(value < root.value){
            root.left = insertBST(root.left, value);
        }
        else{
            root.right = insertBST(root.right, value);
        }
        return root;
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        TreeNode root = null;

        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for(int v : values){
            root = tree.insertBST(root,v);
        }
        System.out.print("Inorder traversal : ");
        tree.inOrder(root);
        System.out.println();

        System.out.print("PreOrder traversal : ");
        tree.PreOrder(root);
    }
    
}
