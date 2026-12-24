public class MyStack2<E> {
    private static class ListNode<E> {
        E val;
        ListNode<E> prev;
        ListNode<E> next;

        public ListNode(E val) {
            this.val = val;
        }
    }
    private ListNode<E> head;
    private ListNode<E> last;
    private int size;

    //入栈
    public E push(E e) {
        ListNode<E> node = new ListNode<>(e);
        if(this.head == null) {
            this.head = node;
            this.last = node;
            size++;
            return e;
        }
        this.last.next = node;
        node.prev = this.last;
        this.last = node;
        size++;
        return e;
    }

    //出栈
    public E pop() {
        if(isEmpty()) {
            throw new StackEmptyException("栈为空");
        }
        E oldVal = this.last.val;
        this.last = this.last.prev;
        if(this.last == null) {
            this.head = null;
        }else{
            this.last.next = null;
        }
        size--;
        return oldVal;
    }

    //查看栈顶元素
    public E peek() {
        if(isEmpty()) {
            throw new StackEmptyException("栈为空");
        }
        return this.last.val;
    }

    //判断栈是否为空
    public boolean isEmpty() {
        return this.head == null;
    }

    //获取栈内元素个数
    public int size() {
        return size;
    }
}
