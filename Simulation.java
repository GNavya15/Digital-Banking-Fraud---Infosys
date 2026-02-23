import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.format.DateTimeFormatter;

public class Simulation {

    public static void main(String[] args) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        for (int i = 1; i <= 5; i++) {

            TransactionModel tx = TransactionGenerator.generateTransaction();

            FraudDetector.checkFraud(tx);

            System.out.println("--------------------------------------------------");
            System.out.println("Transaction #" + i);

            if (tx.isFraud) {
                System.out.println("STATUS: FRAUD ALERT");
                System.out.println("Fraud Type: " + tx.fraudReason);
            } else {
                System.out.println("STATUS: Transaction Successful");
            }

            try (Connection conn = DatabaseConnection.getConnection()) {

                String sql = "INSERT INTO transactions " +
                "(transaction_id, utr_number, account_holder, mobile_number, " +
                "sender_account, receiver_account, type, amount, balance, " +
                "location, device, ip_address, fraud_flag, fraud_reason, timestamp) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, tx.transactionId);
            stmt.setString(2, tx.utrNumber);
            stmt.setString(3, tx.accountHolderName);
            stmt.setString(4, tx.mobileNumber);
            stmt.setString(5, tx.senderAccount);
            stmt.setString(6, tx.receiverAccount);
            stmt.setString(7, tx.type);
            stmt.setDouble(8, tx.amount);
            stmt.setDouble(9, tx.balance);
            stmt.setString(10, tx.location);
            stmt.setString(11, tx.device);
            stmt.setString(12, tx.ipAddress);
            stmt.setBoolean(13, tx.isFraud);
            stmt.setString(14, tx.fraudReason);
            stmt.setTimestamp(15, java.sql.Timestamp.valueOf(tx.timestamp));

            stmt.executeUpdate();

            } catch (Exception e) {
                System.out.println("Database Error: " + e.getMessage());
            }

            System.out.println("Transaction ID: " + tx.transactionId);
            System.out.println("UTR Number: " + tx.utrNumber);
            System.out.println("Account Holder: " + tx.accountHolderName);
            System.out.println("Mobile Number: " + tx.mobileNumber);

            System.out.println("Sender Account: " + tx.senderAccount);
            System.out.println("Receiver Account: " + tx.receiverAccount);

            System.out.println("Transaction Type: " + tx.type);
            System.out.printf("Amount: Rs %.2f\n", tx.amount);
            System.out.printf("Balance: Rs %.2f\n", tx.balance);

            System.out.println("Location: " + tx.location);
            System.out.println("Device: " + tx.device);
            System.out.println("IP Address: " + tx.ipAddress);

            System.out.println("Date & Time: " + tx.timestamp.format(formatter));
            System.out.println("--------------------------------------------------\n");
        }
    }
}
