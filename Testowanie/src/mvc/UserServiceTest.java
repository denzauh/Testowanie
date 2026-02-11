package mvc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private final UserService service = new UserService();

    @Test
    void testHasloPoprawne() {
        assertTrue(service.czyHasloPoprawne("abcdef"));
    }

    @Test
    void testHasloZaKrotkie() {
        assertFalse(service.czyHasloPoprawne("abc"));
    }

    @Test
    void testHasloNull() {
        assertFalse(service.czyHasloPoprawne(null));
    }
}
