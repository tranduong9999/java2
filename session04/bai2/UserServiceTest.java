import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    void testCheckRegistrationAge_BoundaryValid_ShouldReturnTrue() {
        boolean result = userService.checkRegistrationAge(18);
        assertEquals(true, result, "Người 18 tuổi phải được phép đăng ký.");
    }

    @Test
    void testCheckRegistrationAge_BelowRequiredAge_ShouldReturnFalse() {
        boolean result = userService.checkRegistrationAge(17);
        assertEquals(false, result, "Người 17 tuổi không được phép đăng ký.");
    }

    @Test
    void testCheckRegistrationAge_NegativeAge_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(-1);
        }, "Tuổi âm phải ném ra IllegalArgumentException.");
    }
}