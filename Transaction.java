import java.util.Scanner;

class Transaction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String senderAcc;
        String receiverAcc;
        double amount;
        int pin;
        double balance = 100000; 
     
        while (true) {
            System.out.print("Enter Sender Account Number: ");
            senderAcc = sc.nextLine();

            if (senderAcc.matches("\\d{9,18}")) {
                break;
            }
            System.out.println("Invalid Sender Account Number (9–18 digits only)");
        }

        while (true) {
            System.out.print("Enter Receiver Account Number: ");
            receiverAcc = sc.nextLine();

            if (receiverAcc.matches("\\d{9,18}")) {
                break;
            }
            System.out.println("Invalid Receiver Account Number (9 to 18 digits only)");
        }

        while (true) {
            System.out.print("Enter Transaction Amount: ");

            if (!sc.hasNextDouble()) {
                System.out.println("Amount must be numeric");
                sc.next(); 
                continue;
            }

            amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("mount must be greater than zero");
                continue;
            }
    
            if (amount > balance) {
                System.out.println("Insufficient balance");
                continue;
            }
            
            if (amount > 50000) {
                System.out.println("\nFRAUD ALERT! ");
                System.out.println("High value transaction detected.");
                sc.close();
                return;
            }

            sc.nextLine(); 
            break;
        }

        while (true) {
            System.out.print("Enter PIN (4 digits): ");

            if (!sc.hasNextInt()) {
                System.out.println("PIN must be numeric");
                sc.next(); 
                continue;
            }

            pin = sc.nextInt();

            if (pin < 1000 || pin > 9999) {
                System.out.println("PIN must be exactly 4 digits");
                continue;
            }
            break;
        }

        balance -= amount;
        System.out.println("\n Transaction Successful");
        System.out.println("Remaining Balance: " + balance);

        sc.close();
    }
}