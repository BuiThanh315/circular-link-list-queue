//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MyQueue queue = new MyQueue();

    queue.enQueue(10);
    queue.enQueue(20);
    queue.enQueue(30);

    System.out.print("Hàng đợi sau khi enQueue: ");
    queue.displayQueue();

    System.out.println("Lấy ra (deQueue): " + queue.deQueue());
    System.out.println("Lấy ra (deQueue): " + queue.deQueue());

    System.out.print("Hàng đợi còn lại: ");
    queue.displayQueue();
}
