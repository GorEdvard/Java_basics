import org.apache.logging.log4j.*;
import java.util.Scanner;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerStorage executor = new CustomerStorage();

        while (true) {
            String command = scanner.nextLine();
            String[] tokens = command.split("\\s+", 2);

            if (tokens[0].equals("add")) {
                logger.info("Received 'add' command with data: " + tokens[1]);
                executor.addCustomer(tokens[1]);
            } else if (tokens[0].equals("list")) {
                logger.info("Received 'list' command.");
                executor.listCustomers();
            } else if (tokens[0].equals("remove")) {
                logger.info("Received 'remove' command with customer: " + tokens[1]);
                executor.removeCustomer(tokens[1]);
            } else if (tokens[0].equals("count")) {
                logger.info("Received 'count' command.");
                System.out.println("There are " + executor.getCount() + " customers");
            } else if (tokens[0].equals("help")) {
                logger.info("Received 'help' command.");
                System.out.println("Command examples:\n" +
                    "\tadd Василий Петров vasily.petrov@gmail.com +79215637722\n" +
                    "\tlist\n\tcount\n\tremove Василий Петров");
            } else {
                logger.warn("Unknown command entered: " + command);
                System.out.println("Wrong command! Available command examples: \n" +
                    "\tadd Василий Петров vasily.petrov@gmail.com +79215637722\n" +
                    "\tlist\n\tcount\n\tremove Василий Петров");
            }
            try {
                executor.addCustomer(tokens[1]);
            } catch (Exception e) {
                logger.error("Failed to add customer: " + e.getMessage());
            }

        }
    }
}
