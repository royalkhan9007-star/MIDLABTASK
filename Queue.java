package Midlabtask2;

public class Queue {

    public static void main(String[] args) {

        int size = 5;
        int[] queue = new int[size];
        int front = -1;
        int rear = -1;

        // enqueue(10)
        rear++;
        queue[rear] = 10;
        if (front == -1) front = 0;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // enqueue(20)
        rear++;
        queue[rear] = 20;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // enqueue(30)
        rear++;
        queue[rear] = 30;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // dequeue()
        front++;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // enqueue(40)
        rear++;
        queue[rear] = 40;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // enqueue(50)
        rear++;
        queue[rear] = 50;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // dequeue()
        front++;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        // enqueue(60)
        rear++;
        queue[rear] = 60;
        System.out.println("Front = " + front + ", Rear = " + rear);
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
    }

}

