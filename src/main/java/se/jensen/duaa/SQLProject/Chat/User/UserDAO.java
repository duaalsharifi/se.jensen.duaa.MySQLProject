package User;

public interface UserDAO {
    User login(String username, String password);

    User register(User user);
}
