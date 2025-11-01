class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("hello from my thread");
    }
}

public class Example {
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();
        Thread t1 = new Thread(obj);
        Thread t2 = new Thread(obj);
        t2.start();
        t1.start();
    }
}