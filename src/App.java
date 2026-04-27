import service.ContactManager;

import java.util.Scanner;

public final class App {

    public static void start() {
        Scanner sc = new Scanner(System.in);
        ContactManager app = new ContactManager();

        app.menu(sc);
    }
}
