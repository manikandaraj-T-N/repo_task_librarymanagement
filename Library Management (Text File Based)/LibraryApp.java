import java.io.*;
import java.util.*;

public class LibraryApp {

    static final String FILE_NAME = "books.txt";

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Available Books");
            System.out.println("5. View Borrowed Books");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    borrowBook(sc);
                    break;
                case 3:
                    returnBook(sc);
                    break;
                case 4:
                    showBooks("available");
                    break;
                case 5:
                    showBooks("borrowed");
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add a book to text file
    public static void addBook(Scanner sc) throws Exception {
        System.out.print("Enter book title: ");
        String title = sc.nextLine();

        System.out.print("Enter author: ");
        String author = sc.nextLine();

        // Check for duplicate
        if (isDuplicate(title)) {
            System.out.println("❌ Book already exists!");
            return;
        }

        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(title + "," + author + ",available\n");
        fw.close();

        System.out.println("✔ Book added successfully!");
    }

    // Check if title exists
    public static boolean isDuplicate(String title) throws Exception {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return false;

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[0].equalsIgnoreCase(title)) {
                br.close();
                return true;
            }
        }

        br.close();
        return false;
    }

    // Borrow a book
    public static void borrowBook(Scanner sc) throws Exception {
        System.out.print("Enter book title to borrow: ");
        String title = sc.nextLine();

        updateStatus(title, "available", "borrowed");
    }

    // Return a book
    public static void returnBook(Scanner sc) throws Exception {
        System.out.print("Enter book title to return: ");
        String title = sc.nextLine();

        updateStatus(title, "borrowed", "available");
    }

    // Change book status
    public static void updateStatus(String title, String fromStatus, String toStatus) throws Exception {

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("❌ No books found!");
            return;
        }

        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            if (data[0].equalsIgnoreCase(title)) {
                found = true;
                if (!data[2].equals(fromStatus)) {
                    System.out.println("❌ Book is already " + toStatus + "!");
                } else {
                    line = data[0] + "," + data[1] + "," + toStatus;
                    System.out.println("✔ Book " + toStatus + " successfully!");
                }
            }

            lines.add(line);
        }
        br.close();

        PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
        for (String l : lines)
            pw.println(l);
        pw.close();

        if (!found)
            System.out.println("❌ Book not found!");
    }

    // Show available or borrowed books
    public static void showBooks(String status) throws Exception {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("❌ No books available!");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        boolean found = false;

        System.out.println("\n----- " + status.toUpperCase() + " BOOKS -----");

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[2].equalsIgnoreCase(status)) {
                found = true;
                System.out.println("Title: " + data[0] + " | Author: " + data[1]);
            }
        }

        if (!found)
            System.out.println("No books in this category.");

        br.close();
    }
}
