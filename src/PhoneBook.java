import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class PhoneBook {
    static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        String userName;
        String name;
        String contactName;
        String contactNumber;
        String choice;
        String foundName;
        String command;
        String contactExists;
        String searchInput;
        HashMap<String, String> contacts = new HashMap<>();
        contacts.put("Claus", "+10000000000");
        contacts.put("Andrea", "+11000000000");
        userName = welcomeUser(console);
        do {
            System.out.println();
            System.out.println("Welcome to ColsonBook, " + userName + "!");
            System.out.println("1. Add contact.");
            System.out.println("2. Search contact");
            System.out.println("3. Show all contacts.");
            System.out.println("4. Delete contact.");
            System.out.println("5. Exit");
            command = console.nextLine();
            switch (command) {
                case "1": {
                    System.out.println("Do you want to create a new contact?");
                    System.out.println();
                    System.out.printf("%-15s | %15s%n", "Yes", "No");
                    choice = "";
                    while ((!choice.equalsIgnoreCase("Yes")) && (!choice.equalsIgnoreCase("No"))) {
                        choice = console.nextLine();
                        if ((choice.equalsIgnoreCase("Yes"))) {
                            System.out.println("Enter a number, please: ");
                            System.out.println("- Number cannot be empty.");
                            System.out.println("- Number must contain only digits and be at least 10 digits long!");
                            contactNumber = console.nextLine();
                            while (contactNumber.isBlank() || !contactNumber.matches("\\+?[0-9]{10,}")) {
                                System.out.println("Invalid number! Try again.");
                                contactNumber = console.nextLine();
                            }
                            boolean numberExists = true;
                            while (numberExists) {
                                contactExists = null;
                                String normalizedNewNumber = contactNumber.replaceAll("[^0-9]", "");
                                for (String savedNumber : contacts.values()) {
                                    String normalizedSavedNumber = savedNumber.replaceAll("[^0-9]", "");
                                    if (normalizedSavedNumber.equals(normalizedNewNumber)) {
                                        contactExists = savedNumber;
                                        break;
                                    }
                                }
                                if (contactExists != null) {
                                    System.out.println("Contact number already exist.. Try again. ");
                                    contactNumber = console.nextLine();
                                } else {
                                    numberExists = false;
                                }
                            }
                            System.out.println("Enter contact name, please: ");
                            contactName = console.nextLine();
                            while (contactName.isBlank() || !contactName.matches("[a-zA-Z]+")) {
                                System.out.println("Invalid name! Try again.");
                                contactName = console.nextLine();
                            }
                            boolean nameExists = true;
                            while (nameExists) {
                                foundName = null;
                                for (String savedName : contacts.keySet()) {
                                    if (savedName.equalsIgnoreCase(contactName)) {
                                        foundName = savedName;
                                        break;
                                    }
                                }
                                if (foundName != null) {
                                    System.out.println("Contact name already exist.. Try again. ");
                                    contactName = console.nextLine();
                                } else {
                                    nameExists = false;
                                }
                            }
                            contactName = contactName.substring(0, 1).toUpperCase()
                                    + contactName.substring(1).toLowerCase();
                            contacts.put(contactName, contactNumber);
                            System.out.println("Congrats! The contact was successfully added!");
                            System.out.printf("%-15s | %-15s%n", "Name", "Phone");
                            System.out.println("--------------------------------");
                            System.out.printf("%-15s | %-15s%n", contactName, contactNumber);
                            System.out.println();
                            break;
                        } else if (choice.equalsIgnoreCase("No")) {
                            System.out.println("Returning to menu");
                            System.out.println();
                            break;
                        } else {
                            System.out.println("Please enter Yes or No.");
                        }
                    }
                    break;
                }

                case "2": {
                    String foundNumber;
                    String option;
                    while (true) {
                        System.out.println("Enter a contact name:");
                        name = console.nextLine();
                        if (name.isBlank()) {
                            System.out.println("Name cannot be Empty! Try again.");
                            System.out.println();
                            continue;
                        }
                        name = name.substring(0, 1).toUpperCase()
                                + name.substring(1).toLowerCase();
                        foundNumber = searchContact(contacts, name);
                        if (foundNumber != null) {
                            System.out.printf("%-15s | %-15s%n", "Name", "Phone");
                            System.out.println("--------------------------------");
                            System.out.printf("%-15s | %-15s%n", name, foundNumber);
                            System.out.println();
                            break;
                        }
                        System.out.println("Contact doesn't exist.");
                        System.out.println();
                        do {
                            System.out.println("1. Menu");
                            System.out.println("2. Repeat search");
                            System.out.println("3. Exit");
                            option = console.nextLine();
                            if (!option.equals("1")
                                    && !option.equals("2")
                                    && !option.equals("3")) {
                                System.out.println("Invalid choice!");
                                System.out.println();
                            }
                        } while (!option.equals("1")
                                && !option.equals("2")
                                && !option.equals("3"));
                        if (option.equals("1")) {
                            System.out.println("Returning to menu...");
                            System.out.println();
                            break;
                        } else if (option.equals("3")) {
                            System.out.println("Bye!");
                            return;
                        }
                    }
                    break;
                }
                case "3": {
                    if (contacts.isEmpty()) {
                        System.out.println("Your phonebook is empty!");
                        System.out.println();
                    } else {
                        System.out.printf("%-15s | %-15s%n", "Name", "Phone");
                        System.out.println("--------------------------------");
                        for (Map.Entry<String, String> entry : contacts.entrySet()) {
                            System.out.printf("%-15s | %-15s%n", entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                }
                case "4": {
                    String foundNumber;
                    String option;
                    boolean isDeleted;
                    boolean returnToMenu = false;
                    while (true) {
                        System.out.println("Enter a contact name:");
                        name = console.nextLine();
                        if (name.isBlank()) {
                            System.out.println("Invalid name! Try again.");
                            System.out.println();
                            continue;
                        }
                        name = name.substring(0, 1).toUpperCase()
                                + name.substring(1).toLowerCase();
                        foundNumber = searchContact(contacts, name);
                        if (foundNumber != null) {
                            System.out.printf("%-15s | %-15s%n", "Name", "Phone");
                            System.out.println();
                            System.out.printf("%-15s | %-15s%n", name, foundNumber);
                            System.out.println();
                            break;
                        }
                        System.out.println("Contact doesn't exist.");
                        do {
                            System.out.println("1. Menu");
                            System.out.println("2. Repeat search");
                            System.out.println("3. Exit");
                            option = console.nextLine();
                            if (!option.equals("1")
                                    && !option.equals("2")
                                    && !option.equals("3")) {
                                System.out.println("Invalid choice!");
                                System.out.println();
                            }
                        } while (!option.equals("1")
                                && !option.equals("2")
                                && !option.equals("3"));
                        if (option.equals("1")) {
                            returnToMenu = true;
                            System.out.println("Returning to menu...");
                            System.out.println();
                            break;
                        } else if (option.equals("3")) {
                            System.out.println("Bye!");
                            return;
                        }
                    }
                    if (returnToMenu) {
                        break;
                    }
                    System.out.println("Are you sure you want to delete this contact, " + name + "?");
                    System.out.println();
                    System.out.printf("%-15s | %15s%n", "Yes", "No");
                    searchInput = "";
                    while ((!searchInput.equalsIgnoreCase("Yes")) && (!searchInput.equalsIgnoreCase("No"))) {
                        searchInput = console.nextLine();
                        if (searchInput.equalsIgnoreCase("Yes")) {
                            isDeleted = deleteContactByNumber(contacts, foundNumber);
                            if (isDeleted) {
                                System.out.println("Contact " + name + " was successfully deleted!");
                                System.out.println();
                                break;
                            } else {
                                System.out.println("Failed to delete contact! ");
                                System.out.println("Returning to menu...");
                            }
                        } else if (searchInput.equalsIgnoreCase("No")) {
                            System.out.println("Deletion cancelled.");
                            System.out.println("Returning to menu...");
                            break;
                        } else {
                            System.out.println("Please enter Yes or No.");
                        }
                    }
                    break;
                }
                case "5": {
                    break;
                }
                default:
                    System.out.println("Invalid choice.");
                    System.out.println();
            }
        } while (!command.equals("5"));
        System.out.println("Goodbye, " + userName + "!");
        System.out.println();
    }

    static String welcomeUser(Scanner console) {
        String userName;
        System.out.println("Hello! Enter your name, please. ");
        userName = console.nextLine();
        while (userName.isBlank() || !userName.matches("[a-zA-Z]+")) {
            if (userName.isBlank()) {
                System.out.println("Name cannot be Empty!");
                userName = console.nextLine();
            } else if (!userName.matches("[a-zA-Z]+")) {
                System.out.println("Invalid name! Try again.");
                userName = console.nextLine();
            }
        }
        userName = userName.substring(0, 1).toUpperCase()
                + userName.substring(1).toLowerCase();
        return userName;
    }

    static String searchContact(HashMap<String, String> contacts, String name) {
        String foundNumber = null;
        for (String savedName : contacts.keySet()) {
            if (savedName.equalsIgnoreCase(name)) {
                foundNumber = contacts.get(savedName);
                break;
            }
        }
        return foundNumber;
    }

    static boolean deleteContactByNumber(HashMap<String, String> contacts, String number) {
        Iterator<Map.Entry<String, String>> iterator = contacts.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            if (number.equalsIgnoreCase(entry.getValue())) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}