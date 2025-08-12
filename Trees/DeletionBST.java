import java.util.*;
class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        value = val;
    }
}
public class DeletionBST {

    public TreeNode deleteBST(TreeNode root, int value){
        if(root == null){
            return null;
        }
        if(value < root.value){
            root.left = deleteBST(root.left, value);

        }else if(value > root.value){
            root.right = deleteBST(root.right, value);

        }else{
            //3 cases

            //Case 1 : No child
            if(root.left == null && root.right == null){
                return null;
            }

            //Case 2 : One Child
            if(root.left == null){
                return root.right;
            }
            if(root.right == null){
                return root.left;
            }

            //Case 3 : Two Children -> Find Inorder Successor
            TreeNode successor = findMin(root.right);
            root.value = successor.value;
            root.right = deleteBST(root.right, successor.value);
        }
        return root;
    }

    private TreeNode findMin(TreeNode root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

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
        DeletionBST tree = new DeletionBST();
        TreeNode root = null;

        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for(int v : values){
            root = tree.insertBST(root,v);
        }

        System.out.println("Before deletion");
        tree.inOrder(root);
        System.out.println();
        tree.deleteBST(root, 70);
        System.out.println("After Deletion");
        tree.inOrder(root);
        
    }
    
}
