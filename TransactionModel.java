import java.time.LocalDateTime;
import java.util.UUID;

class TransactionModel {

    String accountHolderName;
    String mobileNumber;

    String senderAccount;
    String receiverAccount;

    String transactionId;
    String utrNumber;

    String type; // debit / credit

    double amount;
    double balance;

    String location;
    String device;
    String ipAddress;

    LocalDateTime timestamp;

    boolean isFraud;
    String fraudReason;   // NEW FIELD

    public TransactionModel(String accountHolderName,
                            String mobileNumber,
                            String senderAccount,
                            String receiverAccount,
                            String type,
                            double amount,
                            double balance,
                            String location,
                            String device,
                            String ipAddress) {

        this.accountHolderName = accountHolderName;
        this.mobileNumber = mobileNumber;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.location = location;
        this.device = device;
        this.ipAddress = ipAddress;

        this.timestamp = LocalDateTime.now();
        this.transactionId = UUID.randomUUID().toString();
        this.utrNumber = "UTR" + System.currentTimeMillis();

        this.isFraud = false;
        this.fraudReason = "None";
    }
}

