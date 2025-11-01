import java.util.List;

public class MultiExecutor {

    // المتغير لتخزين قائمة المهام
    private final List<Runnable> tasks; 

    // المنشئ الصحيح: يستقبل قائمة المهام (List<Runnable>)
    public MultiExecutor(List<Runnable> tasks) {
        this.tasks = tasks;
    }

    /**
     * تبدأ جميع المهام بالتوازي، بإنشاء خيط جديد لكل مهمة.
     */
    public void executeAll() { 
        // المرور على كل مهمة في القائمة
        for (Runnable task : tasks) {
            
            // إنشاء خيط جديد للمهمة
            Thread thread = new Thread(task);

            // بدء تشغيل الخيط
            thread.start();
        }
    }
}