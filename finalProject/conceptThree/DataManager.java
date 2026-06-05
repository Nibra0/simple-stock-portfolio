package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.io.*;
import java.util.List;

public class DataManager {
    private static final String DATA_FILE = "market.dat";

    public static void saveData(List<User> users, List<Stock> stocks, List<Admin> admins) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(users);
            out.writeObject(stocks);
            out.writeObject(admins);
        } catch (IOException e) {
            System.out.println("Failed to save data.");
            e.printStackTrace();
        }
    }

    public static boolean loadData(List<User> users, List<Stock> stocks, List<Admin> admins) {
        File file = new File(DATA_FILE);
        if (!file.exists()) return false;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            List<User> loadedUsers = (List<User>) in.readObject();
            List<Stock> loadedStocks = (List<Stock>) in.readObject();
            List<Admin> loadedAdmins = (List<Admin>) in.readObject();

            users.clear();
            stocks.clear();
            admins.clear();

            users.addAll(loadedUsers);
            stocks.addAll(loadedStocks);
            admins.addAll(loadedAdmins);

            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load data.");
            e.printStackTrace();
            return false;
        }
    }
}