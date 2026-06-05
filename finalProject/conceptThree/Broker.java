package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.util.*;

public class Broker {
    public void approveUsers(List<User> users) {
        boolean anyPending = false;
        for (User user : users) {
            if (!user.isApproved()) {
                System.out.println("Approving user: " + user.getUsername());
                user.approve();
                anyPending = true;
            }
        }
        if (!anyPending) {
            System.out.println("No pending users to approve.");
        }
    }

    public void disapproveUsers(List<User> users) {
        boolean anyApproved = false;
        for (User user : users) {
            if (user.isApproved()) {
                System.out.println("Disapproving user: " + user.getUsername());
                user.setApproved(false);
                anyApproved = true;
            }
        }
        if (!anyApproved) {
            System.out.println("No approved users to disapprove.");
        }
    }

    public void deleteUser(List<User> users, String usernameToDelete) {
        Iterator<User> iterator = users.iterator();
        boolean found = false;
        while (iterator.hasNext()) {
            User user = iterator.next();
            if (user.getUsername().equals(usernameToDelete)) {
                iterator.remove();
                found = true;
                System.out.println("User " + usernameToDelete + " deleted successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("User not found.");
        }
    }
    public void viewUsers(List<User> users) {
        if (users.isEmpty()) {
            System.out.println(("No Users Registered."));
        } else {
            System.out.println("Registered Users");
            for (User user : users) {
                String status = user.isApproved() ? "Approved" : "Not Approved";
                System.out.println("_" + user.getUsername() + " [" + status + "]");
            }
        }

    }
}