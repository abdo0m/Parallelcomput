class MyTask extends Thread{
    @Override
    public void run() {
        System.out.println("echoo from my task");
    }
}

public class task {
    public static void main(String[] args) {
        // MyTask obj = new MyTask();
        Thread t1 = new MyTask();
        Thread t2 = new MyTask();
        t2.start();
        t1.start();
    }
}