import Lists.MyList;

public class Main {
    public static void main(String[] args) {
        MyList<Integer> firstList = new MyList<>();
        firstList.addFirst(5);
        firstList.deleteLast();
        firstList.deleteFirst();
        firstList.deleteFirst();
        firstList.deleteFirst();

        firstList.printList();
    }
}