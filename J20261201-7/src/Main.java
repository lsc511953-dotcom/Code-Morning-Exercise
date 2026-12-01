public class Main {
    public static void main(String[] args) {
        MyBinaryTree myBinaryTree = new MyBinaryTree();
        myBinaryTree.createNode();

        myBinaryTree.preOrder();
        myBinaryTree.inOrder();
        myBinaryTree.postOrder();

        System.out.println("二叉树的节点个数为 " + myBinaryTree.size());
        System.out.println("二叉树的叶子节点个数为 " + myBinaryTree.getLeafNodeCount());
        System.out.println("二叉树的第k层节点个数为 " + myBinaryTree.getLevelNodeCount(3));
        System.out.println("二叉树的高度为 " + myBinaryTree.getHeight());
        System.out.println("值为val的节点是否存在 " + myBinaryTree.contains('D'));
        System.out.println("判断是否是完全二叉树 " + myBinaryTree.isCompleteTree());
    }
}
