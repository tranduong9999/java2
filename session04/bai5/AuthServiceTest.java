import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    private AuthService authService;
    private User admin;
    private User moderator;
    private User regularUser;

    @BeforeEach
    void setUp() {
        authService = new AuthService();
        admin = new User("Admin Root", Role.ADMIN);
        moderator = new User("Mod Peter", Role.MODERATOR);
        regularUser = new User("User John", Role.USER);
    }

    @AfterEach
    void tearDown() {
        admin = null;
        moderator = null;
        regularUser = null;
        authService = null;
    }

    @Test
    void testAdminPermissions() {
        assertAll("ADMIN nên có tất cả các quyền",
            () -> assertTrue(authService.canPerformAction(admin, Action.DELETE_USER), "ADMIN phải xóa được user"),
            () -> assertTrue(authService.canPerformAction(admin, Action.LOCK_USER), "ADMIN phải khóa được user"),
            () -> assertTrue(authService.canPerformAction(admin, Action.VIEW_PROFILE), "ADMIN phải xem được profile")
        );
    }

    @Test
    void testModeratorPermissions() {
        assertAll("Kiểm tra quyền của MODERATOR",
            () -> assertFalse(authService.canPerformAction(moderator, Action.DELETE_USER), "MODERATOR không được xóa user"),
            () -> assertTrue(authService.canPerformAction(moderator, Action.LOCK_USER), "MODERATOR phải khóa được user"),
            () -> assertTrue(authService.canPerformAction(moderator, Action.VIEW_PROFILE), "MODERATOR phải xem được profile")
        );
    }

    @Test
    void testUserPermissions() {
        assertAll("Kiểm tra quyền của USER",
            () -> assertFalse(authService.canPerformAction(regularUser, Action.DELETE_USER), "USER không được xóa user"),
            () -> assertFalse(authService.canPerformAction(regularUser, Action.LOCK_USER), "USER không được khóa user"),
            () -> assertTrue(authService.canPerformAction(regularUser, Action.VIEW_PROFILE), "USER phải xem được profile")
        );
    }
}