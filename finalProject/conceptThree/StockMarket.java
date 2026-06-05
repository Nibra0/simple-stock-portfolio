package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.util.*;
import java.util.regex.*;

public class StockMarket {
    private final List<User> users = new ArrayList<>();
    private final List<Stock> stocks = new ArrayList<>();
    private final List<Admin> admins = new ArrayList<>();
    private final transient Scanner scanner = new Scanner(System.in);

    public void mainMenu() {
        while (true) {
            System.out.println("\n1. Login\n2. Register\n3. Admin Login\n4. Exit");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": loginUser(); break;
                case "2": registerUser(); break;
                case "3": adminPanel(); break;
                case "4": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    public void saveData() {
        DataManager.saveData(users, stocks, admins);
    }

    public void loadData() {
        boolean success = DataManager.loadData(users, stocks, admins);
        if (!success || stocks.isEmpty()) { //hard coding the names of stock
            stocks.add(new Stock("Nabil", 1500.0));
            stocks.add(new Stock("KKHC", 800.0));
            stocks.add(new Stock("SJLIC", 500.0));
            stocks.add(new Stock("SJCL", 700.0));
            stocks.add(new Stock("OMPL", 1200.0));
            stocks.add(new Stock("NMIC", 2130.0));
            stocks.add(new Stock("HIDCL", 200.0));
            stocks.add(new Stock("PICL", 570.0));
            stocks.add(new Stock("ICFC", 435.0));
            stocks.add(new Stock("GRDBL", 975.0));
            stocks.add(new Stock("SMATA", 868.0));
        }
        if (admins.isEmpty()) {
            admins.add(new Admin("admin", "admin123"));
        }
    }

    private void registerUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (!Pattern.matches("[a-zA-Z0-9]{4,}", username)) {
            System.out.println("Username must be alphanumeric and at least 4 characters.");
            return;
        }
        users.add(new User(username, password));
        System.out.println("Registered successfully! Your account is pending admin approval.");
    }

    private void loginUser() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.authenticate(password)) {
                if (!user.isApproved()) {
                    System.out.println("Account not approved by admin. Please try again later.");
                    return;
                }
                userMenu(user);
                return;
            }
        }
        System.out.println("Invalid username or password.");
    }

    private void userMenu(User user) {
        while (true) {
            System.out.println("\n1. View Stocks\n2. Add Stock\n3. Sell Stock\n4. View Portfolio\n5. Logout");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": viewStocks(); break;
                case "2": addStockToUser(user); break;
                case "3": sellStockFromUser(user); break;
                case "4": user.viewPortfolio(stocks); break;
                case "5": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void adminPanel() {
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        Admin loggedInAdmin = null;
        for (Admin admin : admins) {
            if (admin.getUsername().equals(username) && admin.authenticate(password)) {
                loggedInAdmin = admin;
                break;
            }
        }

        if (loggedInAdmin == null) {
            System.out.println("Invalid admin credentials.");
            return;
        }

        Broker broker = new Broker();
        while (true) {
            System.out.println("\nAdmin Panel:");
            System.out.println("1. Approve Users");
            System.out.println("2. Disapprove All Users");
            System.out.println("3. Delete a User");
            System.out.println("4. View List of Users");
            System.out.println("5. Update Stock Prices");
            System.out.println("6. Add New Admin");
            System.out.println("7. Delete Admin");
            System.out.println("8. View List of Admins");
            System.out.println("9. Back to Main Menu");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    broker.approveUsers(users);
                    saveData();
                    break;
                case "2":
                    broker.disapproveUsers(users);
                    saveData();
                    break;
                case "3":
                    System.out.print("Enter username to delete: ");
                    String usernameToDelete = scanner.nextLine();
                    broker.deleteUser(users, usernameToDelete);
                    saveData();
                    break;
                case "4":
                    broker.viewUsers(users);
                    break;
                case "5":
                    updateStockPrices();
                    break;
                case "6":
                    addAdmin();
                    break;
                case "7":
                    deleteAdmin();
                    break;
                case "8":
                    viewAdmins();
                    break;
                case "9":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addAdmin() {
        System.out.print("Enter new admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter new admin password: ");
        String password = scanner.nextLine();
        admins.add(new Admin(username, password));
        saveData();
        System.out.println("Admin added successfully.");
    }

    private void deleteAdmin() {
        System.out.print("Enter admin username to delete: ");
        String username = scanner.nextLine();
        Iterator<Admin> iterator = admins.iterator();
        boolean removed = false;

        while (iterator.hasNext()) {
            Admin admin = iterator.next();
            if (admin.getUsername().equals(username)) {
                iterator.remove();
                removed = true;
                System.out.println("Admin " + username + " deleted successfully.");
                break;
            }
        }

        if (!removed) {
            System.out.println("Admin not found.");
        } else {
            saveData();
        }
    }

    private void viewAdmins() {
        if (admins.isEmpty()) {
            System.out.println("No admins available.");
            return;
        }

        System.out.println("List of Admins:");
        for (Admin admin : admins) {
            System.out.println("- " + admin.getUsername());
        }
    }


    private void viewStocks() {
        for (Stock stock : stocks) {
            System.out.println(stock);
        }
    }

    private void addStockToUser(User user) {
        System.out.print("Stock name: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");

        try {
            int qty = Integer.parseInt(scanner.nextLine());
            for (Stock stock : stocks) {
                if (stock.getName().equalsIgnoreCase(name)) {
                    user.addStock(stock.getName(), qty);
                    return;
                }
            }
            System.out.println("Stock not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
        }
    }

    private void sellStockFromUser(User user) {
        System.out.print("Stock name: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");
        try {
            int qty = Integer.parseInt(scanner.nextLine());
            user.sellStock(name, qty);
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
        }
    }

    private void updateStockPrices() {
        System.out.println("\nUpdate Stock Prices:");
        for (Stock stock : stocks) {
            System.out.printf("Current price of %s: $%.2f\n", stock.getName(), stock.getPrice());
            System.out.print("Enter new price (or press Enter to keep current): ");
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                try {
                    double newPrice = Double.parseDouble(input);
                    if (newPrice > 0) {
                        stock.setPrice(newPrice);
                        System.out.printf("Updated price of %s to $%.2f\n", stock.getName(), newPrice);
                    } else {
                        System.out.println("Price must be positive.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Price not updated.");
                }
            }
        }
        saveData();
    }
}
