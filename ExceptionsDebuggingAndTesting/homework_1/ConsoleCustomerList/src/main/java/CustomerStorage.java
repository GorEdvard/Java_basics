import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;



public class CustomerStorage {
    private final Map<String, Customer> storage;
    private static final Logger logger = LogManager.getLogger(CustomerStorage.class);

    public CustomerStorage() {
        storage = new HashMap<>();
    }

    public void addCustomer(String data) {
        final int INDEX_NAME = 0;
        final int INDEX_SURNAME = 1;
        final int INDEX_EMAIL = 2;
        final int INDEX_PHONE = 3;

            String[] components = data.split("\\s+");

            if (components.length != 4) {
                throw new InvalidDataFormatException(
                    "Data should contain name, surname, email, and phone.");
            }

            String name = components[INDEX_NAME] + " " + components[INDEX_SURNAME];
            String email = components[INDEX_EMAIL];
            String phone = components[INDEX_PHONE];

            if (!isValidPhoneNumber(phone)) {
                throw new InvalidPhoneNumberFormatException("Invalid phone number format: " + phone);
            }


            if (!isValidEmail(email)) {
                throw new InvalidEmailFormatException("Invalid email format: " + email);
            }
            storage.put(name, new Customer(name, phone, email));
            logger.info("Customer added: " + name);
        }


    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }

    public void listCustomers() {
        storage.values().forEach(System.out::println);
    }

    public void removeCustomer(String name) {
        storage.remove(name);
    }

    public Customer getCustomer(String name) {
        return storage.get(name);
    }

    public int getCount() {
        return storage.size();
    }
    private boolean isValidPhoneNumber(String phone) {
        String phoneRegex = "^\\+?\\d{10,15}$";
        return Pattern.matches(phoneRegex, phone);
    }
}

