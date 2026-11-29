import java.util.*;
// 1. Weekly Attendance Report

class attend {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter id: ");
        int eid = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter name: ");
        String ename = sc.nextLine();

        int[] att = new int[7];
        int p = 0, a = 0;

        System.out.println("Enter attendance (1=Present, 0=Absent): ");
        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            att[i] = sc.nextInt();

            if (att[i] == 1) {
                p++;
            } else {
                a++;
            }
        }

        double per = (p / 7.0) * 100;
        boolean eli = per >= 90;

        System.out.println("\n--- Attendance Report ---");
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Name: " + ename);
        System.out.println("Present: " + p);
        System.out.println("Absent: " + a);
        System.out.println("Percentage: " + per + "%");
        System.out.println("Eligible: " + eli);
    }
}
