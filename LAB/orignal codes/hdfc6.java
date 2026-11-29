import java.util.*;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class EqualException extends Exception {
    public EqualException(String msg) {
        super(msg);
    }
}

public class hdfc6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine().trim();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Account Balance: ");
        String balInput = sc.nextLine().replace("₹", "").replace(",", "").trim();
        double balance = Double.parseDouble(balInput);

        System.out.print("Enter Withdrawal Amount: ");
        String withInput = sc.nextLine().replace("₹", "").replace(",", "").trim();
        double withdrawal = Double.parseDouble(withInput);

        try {
            if (withdrawal <= 0) {
                throw new Exception("Invalid withdrawal Amount \n");
            }
            if (withdrawal > balance) {
                throw new InsufficientBalanceException("Insufficient Balance");
            }
            if (withdrawal == balance) {
                throw new EqualException("Zero balance");
            }
            System.out.println("Transaction Successful");

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        } catch (EqualException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
