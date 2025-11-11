class Worker extends Thread {
    private String task;
    Worker(String task) { this.task = task; }

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(task + " - step " + i);
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
}

public class ThreadExample3 {
    public static void main(String[] args) {
        Worker t1 = new Worker("Task A");
        Worker t2 = new Worker("Task B");
        Worker t3 = new Worker("Task C");

        t1.start();
        t2.start();
        t3.start();
    }
}
