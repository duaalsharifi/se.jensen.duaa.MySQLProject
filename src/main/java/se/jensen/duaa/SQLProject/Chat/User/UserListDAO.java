package User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserListDAO implements UserDAO {

    private final List<User> users = new ArrayList<>();
    private int nextId = 1;

    @Override
    public User register(User user) {
        user.setId(nextId++);
        users.add(user);
        return user;
    }

    @Override
    public User login(String username, String password) {
        Optional<User> found = users.stream()
                .filter(u -> u.getUsername().equals(username)).findFirst();
        return found.orElse(null);
    }

    public void seedUsers() {
        register(new User("test", "123"));
        register(new User("duaa", "password"));
    }
}
