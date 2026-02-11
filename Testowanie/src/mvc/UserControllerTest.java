package mvc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {

    @Mock
    private UserRepository mockRepository;

    @InjectMocks
    private UserController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testZapisWywolujeRepozytorium() {
        boolean wynik = controller.zapiszUzytkownika("Jan");

        assertTrue(wynik);
        verify(mockRepository, times(1)).zapisz("Jan");
    }

    @Test
    void testBladBazyDanych() {
        doThrow(new RuntimeException("Brak połączenia"))
                .when(mockRepository).zapisz("Adam");

        boolean wynik = controller.zapiszUzytkownika("Adam");

        assertFalse(wynik);
        verify(mockRepository, times(1)).zapisz("Adam");
    }

    @Test
    void testIleUzytkownikow() {
        when(mockRepository.pobierzLiczbeUzytkownikow()).thenReturn(15);

        int liczba = controller.ileUzytkownikow();

        assertEquals(15, liczba);
    }
}
