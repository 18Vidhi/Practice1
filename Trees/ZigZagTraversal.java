import java.util.*;
class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;

    TreeNode(int val){
        value = val;
    }
}
public class ZigZagTraversal {
    public void zigzag(TreeNode root){
        //If tree is empty
        if(root == null){
            return;
        }

        Stack<TreeNode> stack1 = new Stack();
        Stack<TreeNode> stack2 = new Stack();

        stack1.push(root);
        while(!stack1.isEmpty() || !stack2.isEmpty()){
            while(!stack1.isEmpty()){
                TreeNode current = stack1.pop();
                System.out.print(current.value + " ");

                if(current.left != null){
                    stack2.push(current.left);
                }
                if(current.right != null){
                    stack2.push(current.right);
                }

            }
            if(stack2.isEmpty()){
                System.out.println();
            }

            while(!stack2.isEmpty()){
                TreeNode current = stack2.pop();
                System.out.print(current.value + " ");

                if(current.right != null){
                    stack1.push(current.right);
                }
                if(current.left != null){
                    stack1.push(current.left);
                }
            }


        }

    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        ZigZagTraversal tree = new ZigZagTraversal();
        tree.zigzag(root);

        

    }
    
}
