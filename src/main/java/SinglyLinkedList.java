public class SinglyLinkedList {
    private Element first;
    private Element last;

    public SinglyLinkedList() {
        this.first = null;
        this.last = null;
    }

    public void add(int data) {
        Element newElement = new Element(data);
        if (first == null) {
            first = newElement;
            last = newElement;
        } else {
            last.next = newElement;
            last = newElement;
        }
    }

    public Element getHead() {
        return first;
    }

    public boolean isEmpty() {
        return first == null;
    }
}
