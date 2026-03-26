import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserProcessorTest {

    private UserProcessor userProcessor;

    @BeforeEach
    void setUp() {
        userProcessor = new UserProcessor();
    }

    @Test
    void testProcessEmail_ValidEmail_ShouldReturnSameEmail() {
        String result = userProcessor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result, "Email hợp lệ phải được giữ nguyên.");
    }

    @Test
    void testProcessEmail_MissingAtSign_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("usergmail.com");
        }, "Email thiếu '@' phải ném ra ngoại lệ.");
    }

    @Test
    void testProcessEmail_MissingDomain_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("user@");
        }, "Email không có tên miền sau '@' phải ném ra ngoại lệ.");
    }

    @Test
    void testProcessEmail_UpperCaseInput_ShouldReturnLowerCase() {
        String result = userProcessor.processEmail("Example@Gmail.com");
        assertEquals("example@gmail.com", result, "Email phải được chuyển thành chữ thường.");
    }
}