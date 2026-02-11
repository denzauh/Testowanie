package mvc;

public class UserController {

    private UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    public boolean zapiszUzytkownika(String nazwa) {
        if (nazwa == null || nazwa.isEmpty()) return false;

        try {
            repository.zapisz(nazwa);
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    public int ileUzytkownikow() {
        return repository.pobierzLiczbeUzytkownikow();
    }
}
