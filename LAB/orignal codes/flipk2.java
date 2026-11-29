import java.util.*;

public class flipk2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input customer details
        System.out.print("Enter Customer Name: ");
        String cname = sc.nextLine();

        System.out.print("Enter Feedback Message: ");
        String feedback = sc.nextLine();

        System.out.print("Enter Keyword to search: ");
        String keyword = sc.nextLine();

        System.out.println("\n--- Feedback Report ---");
        
        // Constraint: feedback must not be empty
        if (feedback.trim().isEmpty()) {
            System.out.println("Invalid Feedback Message");
            return;
        }

        // Constraint: feedback length <= 500
        if (feedback.length() > 500) {
            System.out.println("Feedback too long!");
            return;
        }

        // Count characters
        int chars = feedback.length();

        // Count words
        String[] words = feedback.trim().split("\\s+");             //imp
        int wordCount = words.length;

        // Case-insensitive keyword search
        int count = 0;
        for (String w : words) {
            if (w.equalsIgnoreCase(keyword)) {
                count++;
            }
        }

        // Display results
        System.out.println("Customer: " + cname);
        System.out.println("Characters = " + chars);
        System.out.println("Words = " + wordCount);

        if (count > 0) {
            System.out.println("Keyword Found = " + count);
        } else {
            System.out.println("Keyword Not Found");
        }

        sc.close();
    }
}
