package Lists;

public class MyList<T> {
    private long size;
    private MyNode<T> head;
    private MyNode<T> tail;

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public MyNode<T> getHead() {
        return head;
    }

    public void setHead(MyNode<T> head) {
        this.head = head;
    }

    public MyNode<T> getTail() {
        return tail;
    }

    public void setTail(MyNode<T> tail) {
        this.tail = tail;
    }

    public void addFirst(T a) {
        MyNode<T> newNode = new MyNode<>(a);
        if (head != null) {
            newNode.setNextNode(head);
            head.setPrevNode(newNode);
            head = newNode;

        } else {
            head = newNode;
            tail = newNode;
        }
        size++;
    }

    public void addLast(T a) {
        MyNode<T> newNode = new MyNode<>(a);
        if (tail != null) {
            newNode.setPrevNode(tail);
            tail.setNextNode(newNode);
            tail = newNode;
        } else {
            tail = newNode;
            head = newNode;
        }
        size++;
    }

    public T deleteLast() {
        T element = tail.getElement();
        tail = tail.getPrevNode();

        if (tail != null){
            tail.setNextNode(null);
        }
        else {
            head = null;
        }
        size--;
        return element;
    }

    public T deleteFirst() {
        T element = head.getElement();
        head = head.getNextNode();

        if (head != null){
            head.setPrevNode(null);
        }
        else {
            head = null;
        }
        size--;
        return element;
    }

    public void printList(){
        MyNode<T> iter = getHead();
        while (iter != null) {
            System.out.println(iter.getElement());
            iter = iter.getNextNode();
        }
    }
}