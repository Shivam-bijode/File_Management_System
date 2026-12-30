
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String fileName = "students.txt";
        int choice;

        do {
            System.out.println("\n===== STUDENT FILE MANAGEMENT =====");
            System.out.println("1. Add Student Record");
            System.out.println("2. View Student Records");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        String roll = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        String marks = sc.nextLine();

                        // FileWriter writes data into the file.
                        // true means append mode: old data is preserved.
                        FileWriter writer = new FileWriter(fileName, true);

                        writer.write(
                                "Name: " + name +
                                        ", Roll Number: " + roll +
                                        ", Marks: " + marks + "\n"
                        );

                        writer.close();

                        System.out.println("Record Saved Successfully!");

                    } catch (IOException e) {
                        System.out.println("Error writing file: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        // FileReader reads data from the file.
                        FileReader reader = new FileReader(fileName);
                        BufferedReader br = new BufferedReader(reader);

                        String line;

                        System.out.println("\n--- Student Records ---");

                        while ((line = br.readLine()) != null) {
                            System.out.println(line);
                        }

                        br.close();

                    } catch (IOException e) {
                        System.out.println("Error reading file: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Thank You! Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}

