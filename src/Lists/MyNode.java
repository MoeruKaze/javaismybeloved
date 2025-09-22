package Lists;

public class MyNode<T> {
    private T element;
    private MyNode<T> nextNode;
    private MyNode<T> prevNode;

    public T getElement() {
        return element;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public MyNode<T> getNextNode() {
        return nextNode;
    }

    public void setNextNode(MyNode<T> nextNode) {
        this.nextNode = nextNode;
    }

    public MyNode<T> getPrevNode() {
        return prevNode;
    }

    public void setPrevNode(MyNode<T> prevNode) {
        this.prevNode = prevNode;
    }

    public MyNode(T element, MyNode<T> nextNode, MyNode<T> prevNode) {
        this.element = element;
        this.nextNode = nextNode;
        this.prevNode = prevNode;
    }

    public MyNode(T element) {
        this.element = element;
        nextNode = null;
        prevNode = null;
    }



}