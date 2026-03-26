import java.lang.management.*;

class DeadlockDetector {
    public static void check() {
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();
        long[] threadIds = bean.findDeadlockedThreads();
        
        System.out.println("Đang quét deadlock...");
        if (threadIds != null) {
            System.err.println("PHÁT HIỆN DEADLOCK! Các Thread ID liên quan: " + Arrays.toString(threadIds));
            for (long id : threadIds) {
                ThreadInfo info = bean.getThreadInfo(id);
                System.err.println("- Thread: " + info.getThreadName() + " đang chờ: " + info.getLockName());
            }
        } else {
            System.out.println("Không phát hiện deadlock.");
        }
    }
}