public class DropStack { //Bu sınıfta kendi Linked List tabanlı Stack veri yapımızı oluşturuyoruz.

    Node top;

    static class Node {

        DropRecord data;
        Node next;

        Node(DropRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    public void push(DropRecord record) { // Eleman ekleme yapılır.

        Node newNode = new Node(record);

        newNode.next = top;

        top = newNode;
    }

    public DropRecord pop() { // Eleman çıkarma yapılır.

        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        DropRecord record = top.data; // En üstteki kaydın referansı saklanır.

        top = top.next;

        return record;
    }

    public DropRecord peek() { // En üstteki eleman görüntülenir.

        if (top == null) {
            System.out.println("Stack is empty.");
            return null;
        }

        return top.data;
    }

    public void printStack() { // Bütün kayıtlar yazdırılır.

        Node temp = top;

        while (temp != null) {

            temp.data.printRecord();

            temp = temp.next;
        }
    }
}