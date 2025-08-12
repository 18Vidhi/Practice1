import java.util.*;

//Binary Tree - Only Two child 
//Child can be Less than or greater than parent 

class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        value = val;
    }

}
public class BinaryTree1 {

    //Types of Traversal in Tree
    //Inorder , PreOrder, PostOrder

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

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        BinaryTree1 tree = new BinaryTree1();
        System.out.println("Traversal In Tree");

        System.out.print("PreOrder Traversal : ");
        tree.PreOrder(root);
        System.out.println();

        System.out.print("InOrder Traversal : ");
        tree.inOrder(root);
        System.out.println();

        System.out.print("PostOrder Traversal : ");
        tree.postOrder(root);
        System.out.println();

    }



    
}
