import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorTest {

    private final UserValidator validator = new UserValidator();

    @Test
    void testValidUsername_TC01() {\
        String username = "user123";

        boolean result = validator.isValidUsername(username);

        assertTrue(result);
    }

    @Test
    void testShortUsername_TC02() {
        String username = "abc";

        boolean result = validator.isValidUsername(username);

        assertFalse(result);
    }

    @Test
    void testUsernameWithSpace_TC03() {
        String username = "user name";

        boolean result = validator.isValidUsername(username);

        assertFalse(result);
    }
}