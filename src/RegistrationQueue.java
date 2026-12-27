public class RegistrationQueue { // Kendi Linked List tabanlı Queue yapımız oluşturuldu.

    Node front;
    Node rear; // Son düğüme doğrudan erişim sağlanır.
    int size = 0;

    static class Node {

        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    public void enqueue(RegistrationRequest request) { // Kayıt talebi eklenir.

        Node newNode = new Node(request);

        if (rear == null) { // Queue boş.
            front = newNode;
            rear = newNode;
        } else { // Queue boş değil.
            rear.next = newNode;
            rear = newNode; // Kuyruğun sonunu gösteren referansı güncellenir.
        }

        size++;
    }

    public RegistrationRequest dequeue() { // Kayıt talebi çıkarılır.

        if (front == null) {
            System.out.println("Queue is empty.");
            return null;
        }

        RegistrationRequest request = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return request;
    }

    public int size() {
        return size;
    }

    public void printQueue() { // Bütün talepler yazdırılır.

        Node temp = front;

        while (temp != null) {

            temp.data.printRequest();

            temp = temp.next;
        }
    }
}