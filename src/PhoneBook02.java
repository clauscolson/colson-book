import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PhoneBook02 {
    static void main(String[] args) {
        String choice;
        String contactNumber;
        String contactName;
        String name;
        String foundName;
        HashMap<String, String> contacts = new HashMap<>();
        Scanner choosing = new Scanner(System.in);
        do {
            System.out.println("Welcome!");
            System.out.println("1. Create new contact. ");
            System.out.println("2. Search contact. ");
            System.out.println("3. Show all contacts. ");
            System.out.println("4. Exit. ");
            choice = choosing.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Enter a number, please: ");
                    System.out.println("- Number cannot be empty.");
                    System.out.println("- Number must contain only digits and be at least 10 digits long!");
                    contactNumber = choosing.nextLine();
                    while (contactNumber.isBlank() || !contactNumber.matches("\\+?[0-9]{10,}")) {
                        System.out.println("Invalid number! Try again.");
                        contactNumber = choosing.nextLine();
                    }
                    System.out.println("Enter contact name, please: ");
                    System.out.println("*enter a valid name using English letters and it must begin with a capital letter!");
                    contactName = choosing.nextLine();
                    while (contactName.isBlank() || !contactName.matches("[A-Z][a-zA-Z]+")) {
                        if (contactName.isBlank()) {
                            System.out.println("Name cannot be Empty!");
                            contactName = choosing.nextLine();
                        } else if(!contactName.matches("[A-Z][a-zA-Z]+")) {
                            System.out.println("Invalid name! Try again.");
                            contactName = choosing.nextLine();
                        }
                    }
                    contacts.put(contactName, contactNumber);
                    System.out.println("Congrats! The contact was successfully added! : " + contacts.get(contactName));
                    break;
                case "2":
                    foundName = null;
                    System.out.println("Enter a contact name : ");
                    name = choosing.nextLine();
                    for (String savedName : contacts.keySet()) {
                        if (savedName.equalsIgnoreCase(name)) {
                            foundName = savedName;
                            System.out.println("Your contact : " + foundName);
                            break;
                        }
                    }
                    if (foundName != null) {
                        System.out.println("The contact number: " + contacts.get(foundName));
                    } else {
                        System.out.println("Contact not found. Try again! ");
                    }
                    break;
                case "3":
                    if (contacts.isEmpty()) {
                        System.out.println("Your phonebook is empty!");
                    } else {
                        for (Map.Entry<String, String> entry : contacts.entrySet()) {
                            System.out.println(entry.getKey() + " : " + entry.getValue());
                        }
                    }
                    break;
            }
        } while (!choice.equals("4"));
        System.out.println("Bye!");
    }
}
