// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // Check arguments
        if (args[0].equals("l")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                String[] employees = l.split(",");

                for (String emp : employees) {
                    System.out.println(emp);
                }

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Loaded.");
        }

        else if (args[0].equals("s")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                System.out.println(l);

                String[] employees = l.split(",");
                Random rand = new Random();
                int idx = rand.nextInt(employees.length);

                System.out.println(employees[idx]);

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Loaded.");
        }

        else if (args[0].contains("+")) {

            System.out.println("Loading data ...");
            try {
                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt", true));

                String newEmployee = args[0].substring(1);
                w.write(", " + newEmployee);
                w.close();

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Loaded.");
        }

        else if (args[0].contains("?")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                String[] employees = l.split(",");

                boolean found = false;
                String nameToSearch = args[0].substring(1);

                for (int i = 0; i < employees.length && !found; i++) {
                    if (employees[i].equals(nameToSearch)) {
                        System.out.println("Employee found!");
                        found = true;
                    }
                }

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Loaded.");
        }

        else if (args[0].contains("c")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                char[] chars = l.toCharArray();

                boolean inWord = false;
                int wordCount = 0;

                for (char c : chars) {
                    if (c == ' ') {
                        if (!inWord) {
                            wordCount++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }

                System.out.println(wordCount + " word(s) found " + chars.length);

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Loaded.");
        }

        else if (args[0].contains("u")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                String[] employees = l.split(",");

                String nameToUpdate = args[0].substring(1);

                for (int i = 0; i < employees.length; i++) {
                    if (employees[i].equals(nameToUpdate)) {
                        employees[i] = "Updated";
                    }
                }

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));

                w.write(String.join(",", employees));
                w.close();

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Updated.");
        }

        else if (args[0].contains("d")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader r = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream("employees.txt")));

                String l = r.readLine();
                String[] employees = l.split(",");

                String toDelete = args[0].substring(1);

                List<String> list = new ArrayList<>(Arrays.asList(employees));
                list.remove(toDelete);

                BufferedWriter w = new BufferedWriter(
                        new FileWriter("employees.txt"));

                w.write(String.join(",", list));
                w.close();

            } catch (Exception e) {
                // Handle silently
            }

            System.out.println("Data Deleted.");
        }
    }
}
