import java.util.Scanner;

interface Payment {
    void processPayment();
}

class PaymentMode implements Payment {
    @Override
    public void processPayment() {
        System.out.println(", Payment Successful");
    }
}

abstract class Product {
    protected String productId;
    protected String productName;
    protected double price;
    protected double discount;

    public Product(String productId, String productName, double price, double discount) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.discount = discount;
    }

    public abstract double calculateFinalPrice();

    public double calculateFinalPrice(double additionalDiscount) {
        return calculateFinalPrice() - additionalDiscount;
    }
}

class ElectronicsProduct extends Product {
    public ElectronicsProduct(String productId, String productName, double price, double discount) {
        super(productId, productName, price, discount);
    }

    @Override
    public double calculateFinalPrice() {
        return price - (price * (discount / 100.0));
    }
}

class ApplianceProduct extends Product {
    public ApplianceProduct(String productId, String productName, double price, double discount) {
        super(productId, productName, price, discount);
    }

    @Override
    public double calculateFinalPrice() {
        return price - (price * (discount / 100.0));
    }
}

public class flip5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine().trim();

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine().trim();

        System.out.print("Enter Price: ");
        String priceInput = sc.nextLine().replace("₹", "").replace(",", "").trim();
        double price = Double.parseDouble(priceInput);

        if (price <= 0) {
            System.out.println("Invalid Product Price");
            sc.close();
            return;
        }

        System.out.print("Enter Discount(in %): ");
        String discountInput = sc.nextLine().replace("%", "").trim();
        double discount = Double.parseDouble(discountInput);

        System.out.print("Enter Payment Mode: ");
        String paymentMode = sc.nextLine().trim();

        Product product;
        if (productName.equalsIgnoreCase("Laptop") || productName.equalsIgnoreCase("Smart Watch")) {
            product = new ElectronicsProduct(productId, productName, price, discount);
        } else {
            product = new ApplianceProduct(productId, productName, price, discount);
        }

        double finalPrice = product.calculateFinalPrice();

        String formattedPrice;
        if (finalPrice == (long) finalPrice) {
            formattedPrice = String.format("%,d", (long) finalPrice);
        } else {
            formattedPrice = String.format("%,.2f", finalPrice);
        }

        System.out.print("Final Price = " + formattedPrice);
        Payment payment = new PaymentMode();
        payment.processPayment();

        sc.close();
    }
}
