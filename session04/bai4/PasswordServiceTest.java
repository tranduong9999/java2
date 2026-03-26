import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class PasswordServiceTest {

    private final PasswordService passwordService = new PasswordService();

    @Test
    void testEvaluatePasswordStrength_AllCases() {
        assertAll("Kiểm tra tổng thể các mức độ mật khẩu",
            () -> assertEquals("Mạnh", passwordService.evaluatePasswordStrength("Abc123!@"), "TC01: Đủ tiêu chuẩn phải là Mạnh"),
            
            () -> assertEquals("Trung bình", passwordService.evaluatePasswordStrength("abc123!@"), "TC02: Thiếu chữ hoa"),
            () -> assertEquals("Trung bình", passwordService.evaluatePasswordStrength("ABC123!@"), "TC03: Thiếu chữ thường"),
            () -> assertEquals("Trung bình", passwordService.evaluatePasswordStrength("Abcdef!@"), "TC04: Thiếu số"),
            () -> assertEquals("Trung bình", passwordService.evaluatePasswordStrength("Abc12345"), "TC05: Thiếu ký tự đặc biệt"),
            
            () -> assertEquals("Yếu", passwordService.evaluatePasswordStrength("Ab1!"), "TC06: Quá ngắn"),
            () -> assertEquals("Yếu", passwordService.evaluatePasswordStrength("password"), "TC07: Chỉ có chữ thường"),
            () -> assertEquals("Yếu", passwordService.evaluatePasswordStrength("ABC12345"), "TC08: Chỉ có chữ hoa và số")
        );
    }
}