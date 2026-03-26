// 1. Vấn đề gì sẽ xảy ra?
// Lớp SuperAdmin sẽ bị lỗi biên dịch (Compile-time error). Trình biên dịch sẽ báo lỗi với nội dung đại loại như: "class SuperAdmin inherits unrelated defaults for logActivity(String) from types UserActions and AdminActions".

// 2. Cách giải quyết
// Lập trình viên bắt buộc phải ghi đè (override) phương thức bị xung đột trong lớp SuperAdmin. Tại đây, bạn có 3 lựa chọn:

// Viết một logic hoàn toàn mới.

// Chỉ định gọi logic của UserActions.

// Chỉ định gọi logic của AdminActions.

package java2.session02.Bai5;

interface UserActions {
    default void logActivity(String activity) {
        System.out.println("User log: " + activity);
    }
}

interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Admin log: " + activity);
    }
}

class SuperAdmin implements UserActions, AdminActions {

    @Override
    public void logActivity(String activity) {
        // Chon logic cua AdminActions de giai quyet xung dot
        AdminActions.super.logActivity(activity);
    }
    
    public void performSpecialTask() {
        logActivity("Performing super admin task");
    }
}

public class Main {
    public static void main(String[] args) {
        SuperAdmin sa = new SuperAdmin();
        sa.performSpecialTask();
    }
}