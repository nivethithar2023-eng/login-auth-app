import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    @Test
    void testValidLogin() {
        assertTrue(AuthService.login("admin", "password123"));
    }

    @Test
    void testInvalidPassword() {
        assertFalse(AuthService.login("admin", "wrongpass"));
    }

    @Test
    void testInvalidUser() {
        assertFalse(AuthService.login("unknown", "password"));
    }
}