public class MyQueue {
    private class Node {
        public int data;
        public Node link;

        public Node(int data) {
            this.data = data;
            this.link = null;
        }
    }

    private Node front;
    private Node rear;

    public MyQueue() {
        this.front = null;
        this.rear = null;
    }

    public void enQueue(int data) {
        Node newNode = new Node(data);

        if (this.front == null) {
            this.front = this.rear = newNode;
        } else {
            this.rear.link = newNode;
            this.rear = newNode;
        }
        this.rear.link = this.front;
    }

    public Integer deQueue() {
        if (this.front == null) {
            return null;
        }

        int value = this.front.data;

        if (this.front == this.rear) {
            this.front = this.rear = null;
        } else {
            this.front = this.front.link;
            this.rear.link = this.front;
        }

        return value;
    }

    public void displayQueue() {
        if (this.front == null) {
            System.out.println("Queue is empty");
            return;
        }
        Node temp = this.front;
        do {
            System.out.print(temp.data + " ");
            temp = temp.link;
        } while (temp != this.front);
        System.out.println();
    }
}