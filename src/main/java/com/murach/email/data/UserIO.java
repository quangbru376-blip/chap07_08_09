package com.murach.email.data;

import com.murach.email.business.User;
import java.io.*;
import java.util.*;

public class UserIO {

    public static void addRecord(User user, String filename) throws IOException {
        File file = new File(filename);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.println(user.getEmail() + "|"
                    + user.getFirstName() + "|"
                    + user.getLastName());
        }
    }

    public static User getUser(String emailAddress, String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            return new User();
        }
        User user = new User();
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 3) {
                    String email = t.nextToken();
                    if (email.equalsIgnoreCase(emailAddress)) {
                        String firstName = t.nextToken();
                        String lastName = t.nextToken();
                        user.setEmail(emailAddress);
                        user.setFirstName(firstName);
                        user.setLastName(lastName);
                    }
                }
                line = in.readLine();
            }
        }
        return user;
    }

    public static ArrayList<User> getUsers(String filename) throws IOException {
        ArrayList<User> users = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                try {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    String emailAddress = t.nextToken();
                    String firstName = t.nextToken();
                    String lastName = t.nextToken();
                    User user = new User(firstName, lastName, emailAddress);
                    users.add(user);
                } catch (NoSuchElementException ignored) {
                    // skip malformed line
                }
                line = in.readLine();
            }
        }
        return users;
    }

    public static HashMap<String, User> getUsersMap(String filename) throws IOException {
        HashMap<String, User> users = new HashMap<>();
        File file = new File(filename);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                try {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    String emailAddress = t.nextToken();
                    String firstName = t.nextToken();
                    String lastName = t.nextToken();
                    User user = new User(firstName, lastName, emailAddress);
                    users.put(emailAddress, user);
                } catch (NoSuchElementException ignored) {
                    // skip malformed line
                }
                line = in.readLine();
            }
        }
        return users;
    }
}
