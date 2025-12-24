public class TreatmentQueue {
    private Node front, rear; // Kuyruğun başı ve sonu
    private int count = 0;

    private class Node {
        TreatmentRequest request;
        Node next;
        Node(TreatmentRequest request) { this.request = request; }
    }

    // Sıraya ekle [cite: 53]
    public void enqueue(TreatmentRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Sıradan çıkar (İlk geleni) [cite: 54]
    public TreatmentRequest dequeue() {
        if (front == null) return null;
        TreatmentRequest req = front.request;
        front = front.next;
        if (front == null) rear = null;
        count--;
        return req;
    }

    public int size() { return count; } // [cite: 55]

    public void printQueue() { // [cite: 56]
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.request);
            temp = temp.next;
        }
    }
}