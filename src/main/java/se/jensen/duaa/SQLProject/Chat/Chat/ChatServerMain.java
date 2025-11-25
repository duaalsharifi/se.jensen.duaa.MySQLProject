package Chat;

import java.io.IOException;

public class ChatServerMain {
    public static void main(String[] args) throws IOException {
        new ChatServer(5555).start();
    }
}
