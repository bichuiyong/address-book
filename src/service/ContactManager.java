package service;

import model.Contact;

import java.util.*;
import java.util.regex.Pattern;

public final class ContactManager {
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+\\d{12}|0\\d{9})$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private List<Contact> contactsList = new ArrayList<>();
    private Set<Contact> contactsSet = new HashSet<>();
    private Map<String, List<Contact>> contactsGroup = new HashMap<>();


    public void menu(Scanner sc) {
        boolean exit = true;

        while (exit) {
            System.out.println("============= Меню =============");
            System.out.println("1. Добавить контакт");
            System.out.println("2. Удалить контакт");
            System.out.println("3. Посмотреть все контакты");
            System.out.println("4. Найти контакт");
            System.out.println("5. Просмотр контактов по группе");
            System.out.println("0. Выход");
            System.out.print("\nВвод: ");

            String input = readFromConsole(sc);

            switch (input) {
                case "1":
                    addNewContact(sc);
                    break;

                case "2":
                    System.out.println("Удалить контакт...");

                    break;

                case "3":
                    showAllContacts();

                    break;

                case "4":
                    findContactByName(sc);

                    break;

                case "5":
                    System.out.println("Просмотр контактов по группе...");
                    break;

                case "0":
                    System.out.println("\nЗавершение программы...");
                    sc.close();
                    exit = false;
                    break;

                default:
                    System.out.println("\nНекорректный ввод! Попробуйте снова\n");
                    break;
            }
        }
    }

    private void findContactByName(Scanner sc) {
        String name = readName(sc);
        Contact findContact = checkContactExistOrNot(name);

        if (findContact != null) {
            System.out.println(findContact.toString());
            return;
        }

        System.out.println("Контакт не был найден...");
    }

    private Contact checkContactExistOrNot(String name) {
        for (Contact contact : contactsList) {
            if (contact.getName().equalsIgnoreCase(name)) return contact;
        }

        return null;
    }

    private String readFromConsole(Scanner sc) {
        return sc.nextLine();
    }

    private void showAllContacts() {
        System.out.println();

        for (Contact contact : contactsList) {
            System.out.println(contact.toString());
        }

        System.out.println();
    }

    private void addNewContact(Scanner sc) {
        String name = readName(sc);
        String phoneNumber = readPhone(sc);
        String email = readEmail(sc);
        String contactGroup = readContactGroup(sc);

        Contact newContact = new Contact(
                                    name,
                                    phoneNumber,
                                    email,
                                    contactGroup
        );

        if (contactsSet.contains(newContact)) {
            System.out.println("Контакт с такими данными уже существует в книге контактов!");
            return;
        }

        contactsList.add(newContact);
        contactsSet.add(newContact);
        addToGroup(newContact);

        System.out.println("\nКонтакт успешно сохранен...\n");
    }

    private void addToGroup(Contact newContact) {
        List<Contact> contactsListNewOrExist = contactsGroup.getOrDefault(newContact.getGroup(), new ArrayList<>());
        contactsListNewOrExist.add(newContact);
        contactsGroup.put(newContact.getGroup(), contactsListNewOrExist);
    }

    private String readName(Scanner sc) {
        while (true) {
            System.out.print("Введите имя контакта: ");
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Ошибка: Имя не может быть пустым.\n");
        }
    }

    private String readPhone(Scanner sc) {
        while (true) {
            System.out.print("Введите номер телефона: ");
            String phone = sc.nextLine().trim();

            if (phone.isEmpty()) {
                System.out.println("Ошибка: поле не может быть пустым\n");
                continue;
            }

            String normalized = normalizePhone(phone);

            if (isValidPhone(normalized)) {
                return normalized;
            }

            System.out.println("\nОшибка: Введите номер в формате +999888777555 или 0999888777");
        }
    }

    private String normalizePhone(String phone) {
        if (phone.startsWith("+")) {
            return "+" + phone.substring(1).replace("\\D", "");
        } else {
            return phone.replace("\\D", "");
        }
    }

    private boolean isValidPhone(String phone) {
        return PHONE_PATTERN.matcher(phone).matches();
    }

    private String readEmail(Scanner sc) {
        while (true) {
            System.out.print("Введите почту: ");
            String email = sc.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("\nОшибка: поле не может быть пустым\n");
                continue;
            }

            if (isValidEmail(email)) {
                return email;
            }

            System.out.println("\nОшибка: Некорректный Email, попробуйте снова");
        }
    }

    private boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    private String readContactGroup(Scanner sc) {
        while (true) {
            System.out.print("Введите название группы: ");
            String group = sc.nextLine().trim();

            if (!group.isEmpty()) {
                return group.substring(0, 1).toUpperCase() +
                        group.substring(1).toLowerCase();
            }

            System.out.println("Ошибка: поле не может быть пустым\n");
        }
    }
}
