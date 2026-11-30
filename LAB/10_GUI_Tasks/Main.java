import java.util.*;
// weekly attendance report of more weeks

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter id");
        int eid = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Enter name");
        String ename = sc.nextLine();

        System.out.println("Enter number of days (multiple of 7): ");
        int days = sc.nextInt();

        int week = 1;
        int totalP = 0, totalA = 0;

        while (week <= days / 7) {
            int p = 0, a = 0;
            System.out.println("Week " + week + " attendance (1=Present, 0=Absent):");
            
            for (int i = 0; i < 7; i++) {
                System.out.println("Day " + (i + 1) + ": ");
                int att = sc.nextInt();
                if (att == 1) {
                    p++;
                } else {
                    a++;
                }
            }
            
System.out.println("Week " + week + " :Present " + p + ", Absent " + a);
            totalP += p;
            totalA += a;
            week++;
        }

        double per = (totalP / (double) days) * 100;
        boolean eli = per >= 90;

        System.out.println("Employee id " + eid);
        System.out.println("Employee name " + ename);
        System.out.println("Total Present " + totalP);
        System.out.println("Total Absent " + totalA);
        System.out.println("Percentage " + per + "%");
        System.out.println("Eligible " + eli);
    }
}
