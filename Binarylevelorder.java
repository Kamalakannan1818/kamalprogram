import java.util.*;
class TreeNode{
    int value;
    TreeNode left,right;
    TreeNode (int value){
        this.value=value;
        left=right=null;
    }
}
public class Binarylevelorder{

public static void main(String[]args){
    Binarylevelorder b=new Binarylevelorder();
    TreeNode root= new TreeNode(18);;
    root.left=new TreeNode(4);
    root.right=new TreeNode(9);
    root.left.left=null;
    root.left.right=null;
    root.right.left= null;
    root. right.right= new TreeNode(7);
    List<List<Integer>> result=b.Levelorder(root);
    System.out.println(result);



}
public List<List<Integer>> Levelorder(TreeNode root)
{
    List<List<Integer>>outputlist =new LinkedList<>();
    if(root==null)
      return null;
Queue<TreeNode>q=new LinkedList<>();
q.add(root);
while ( !q.isEmpty()) {
    List<Integer>listforeachlevel=new LinkedList<>();
    int size=q.size();
    for (int i = 0; i < size; i++) {
        TreeNode node=q.poll();
        listforeachlevel.add(node.value);
        if(node.left!=null)q.add(node.left);
        if(node.right!=null)q.add(node.right);
    }
    outputlist.add( listforeachlevel);
}
return outputlist;


}
}