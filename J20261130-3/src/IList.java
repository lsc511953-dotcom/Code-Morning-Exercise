public interface IList<E> {
    //打印链表
    void display();
    //获取链表节点个数
    int size();
    //判断链表是否存在指定元素
    boolean contains(Object toFind);
    //头插
    void addFirst(E data);
    //尾插
    void addLast(E data);
    //在任意位置插入
    void add(int index,E data);
    //删除第一次出现的指定元素
    boolean remove(Object toFind);
    //删除所有指定元素
    boolean removeAllKeys(Object toFind);
    //清空链表
    void clear();
}
