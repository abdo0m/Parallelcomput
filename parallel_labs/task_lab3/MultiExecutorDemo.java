import java.util.Arrays;
import java.util.List;

public class MultiExecutorDemo {

    public static void main(String[] args) {
        

        Runnable task1 = () -> {
            System.out.println("Task 1 executed by: " + Thread.currentThread().getName());
        };

        Runnable task2 = () -> {
            System.out.println("Task 2 executed by: " + Thread.currentThread().getName());
        };

        Runnable task3 = () -> {
            System.out.println("Task 3 executed by: " + Thread.currentThread().getName());
        };

        List<Runnable> tasks = Arrays.asList(task1, task2, task3);

        MultiExecutor executor = new MultiExecutor(tasks);

        System.out.println("Main Thread (" + Thread.currentThread().getName() + "): Starting all tasks concurrently...");
        executor.executeAll();
        System.out.println("Main Thread (" + Thread.currentThread().getName() + "): All threads have been started.");
    }
}