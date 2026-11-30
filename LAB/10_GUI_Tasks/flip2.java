
// same new code that inputs only customer name, feedback message and 3 different keywords and displays the count of each keyword in the feedback message.
import java.util.*;
public class flip2{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        // Input customer name
        System.out.print("Enter Customer Name: ");
        String cname = sc.nextLine();
        
        // Input feedback message
        System.out.print("Enter Feedback Message: ");
        String feedback = sc.nextLine();
        
        // Input 3 different keywords       
        System.out.print("Enter Keyword 1: ");
        String keyword1 = sc.nextLine();
        
        System.out.print("Enter Keyword 2: ");
        String keyword2 = sc.nextLine();
        
        System.out.print("Enter Keyword 3: ");
        String keyword3 = sc.nextLine();
        
        System.out.println("\n--- Feedback Report ---");
        
        // Constraint: feedback must not be empty
        if (feedback.trim().isEmpty()) {
            System.out.println("Invalid Feedback Message");
            sc.close();
            return;
        }
        
        // Constraint: feedback length <= 500
        if (feedback.length() > 500) {
            System.out.println("Feedback too long!");
            sc.close();
            return;
        }
        
        // Split feedback into words
        String[] words = feedback.trim().split("\\s+");
        
        // Count occurrences of each keyword (case-insensitive)
        int count1 = 0, count2 = 0, count3 = 0;
        for (String w : words) {
            if (w.equalsIgnoreCase(keyword1)) {
                count1++;
            }
            if (w.equalsIgnoreCase(keyword2)) {
                count2++;
            }
            if (w.equalsIgnoreCase(keyword3)) {
                count3++;
            }
        }
        
        // Display results
        System.out.println("Customer: " + cname);
        System.out.println("Feedback: " + feedback);
        System.out.println("\nKeyword Counts:");
        System.out.println("\"" + keyword1 + "\" = " + count1);
        System.out.println("\"" + keyword2 + "\" = " + count2);
        System.out.println("\"" + keyword3 + "\" = " + count3);
        
        sc.close();
    }
}
