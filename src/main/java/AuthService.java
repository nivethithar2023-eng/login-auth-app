import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private static Map<String, String> users = new HashMap<>();

    static {
        users.put("admin", "password123");
        users.put("user", "user123");
    }

    public static boolean login(String username, String password) {
        return users.containsKey(username) &&
               users.get(username).equals(password);
    }

    public static void main(String[] args) {
        System.out.println("Auth Service Running...");
    }
}