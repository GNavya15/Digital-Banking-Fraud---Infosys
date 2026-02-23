import java.util.Random;

class TransactionGenerator {

    static Random random = new Random();

    static String[] locations = {"Chennai", "Mumbai", "Delhi", "Bangalore"};
    static String[] devices = {"Android", "iPhone", "Web", "ATM"};

    static String[] names = {
            "Aarav", "Diya", "Arjun ",
            "Meera", "Rohan", "Sneha"
    };

    // Indian phone number (+91)
    static String generatePhoneNumber() {
        return "+91" + (6000000000L + random.nextInt(399999999));
    }

    static String generateAccountNumber() {
        int length = 9 + random.nextInt(10);  // 9–18 digits
        StringBuilder acc = new StringBuilder();
        acc.append(1 + random.nextInt(9));
        for (int i = 1; i < length; i++) {
            acc.append(random.nextInt(10));
        }
        return acc.toString();
    }

    static String generateIP() {
        return random.nextInt(255) + "." +
               random.nextInt(255) + "." +
               random.nextInt(255) + "." +
               random.nextInt(255);
    }

    static double generateAmount() {
        double amount = 100 + (100000 - 100) * random.nextDouble();
        //return Math.round(amount * 100.0) / 100.0;
        return amount;
    }

    static double generateBalance() {
        return 100000 + random.nextInt(900000);
    }

    static TransactionModel generateTransaction() {

        return new TransactionModel(
                names[random.nextInt(names.length)],
                generatePhoneNumber(),
                generateAccountNumber(),
                generateAccountNumber(),
                "debit",
                generateAmount(),
                generateBalance(),
                locations[random.nextInt(locations.length)],
                devices[random.nextInt(devices.length)],
                generateIP()
        );
    }
}


