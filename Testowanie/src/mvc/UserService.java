package mvc;

public class UserService {

    public boolean czyHasloPoprawne(String haslo) {
        if (haslo == null) return false;
        return haslo.length() >= 6;
    }
}
