class FraudDetector {

    static void checkFraud(TransactionModel tx) {

        // Rule 1: High Amount
        if (tx.amount > 50000) {
            tx.isFraud = true;
            tx.fraudReason = "High Value Transaction (Amount > 50,000)";
            return;
        }

        // Rule 2: Web device + high amount
        if (tx.device.equals("Web") && tx.amount > 30000) {
            tx.isFraud = true;
            tx.fraudReason = "Suspicious Web Transaction with High Amount";
            return;
        }

        // Rule 3: Insufficient balance
        if (tx.type.equals("debit") && tx.amount > tx.balance) {
            tx.isFraud = true;
            tx.fraudReason = "Insufficient Balance Attempt";
            return;
        }
    }
}
