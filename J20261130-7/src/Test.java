public class Test {
    public static void main(String[] args) {
        MyBinaryTree tree = new MyBinaryTree();
        tree.createNode();

        System.out.print("前序遍历: ");
        tree.preOrder();      // A B D E H C F G


        System.out.print("中序遍历: ");
        tree.inOrder();       // D B E H A F C G


        System.out.print("后序遍历: ");
        tree.postOrder();     // D H E B F G C A


        System.out.print("层序遍历: ");
        tree.levelOrder();    // A B C D E F G H


        System.out.println("节点总数: " + tree.size());               // 8
        System.out.println("叶子节点数: " + tree.getLeafNodeCount()); // 4
        System.out.println("第3层节点数: " + tree.getLevelNodeCount(3)); // 4
        System.out.println("树高度: " + tree.getHeight());           // 4
        System.out.println("包含 'H': " + tree.contains('H'));       // true
        System.out.println("包含 'Z': " + tree.contains('Z'));       // false
        System.out.println("是否完全二叉树: " + tree.isCompleteTree()); // false
    }
}