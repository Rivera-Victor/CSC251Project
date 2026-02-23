/**
 * The Policy class stores information about an insurance policy
 * and provides methods to calculate BMI and policy price.
 */

public class Policy {

    private static int policyCount = 0;

    private int policyNumber;
    private String providerName;
    private PolicyHolder policyHolder;

    public Policy(int policyNumber, String providerName, PolicyHolder policyHolder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;

        // Defensive copy (Chapter 8 requirement)
        this.policyHolder = new PolicyHolder(
            policyHolder.getFirstName(),
            policyHolder.getLastName(),
            policyHolder.getAge(),
            policyHolder.getSmokingStatus(),
            policyHolder.getHeight(),
            policyHolder.getWeight()
        );

        policyCount++;
    }

    public int getPolicyNumber() { return policyNumber; }

    public String getProviderName() { return providerName; }

    public PolicyHolder getPolicyHolder() {
        // Defensive copy again (VERY important)
        return new PolicyHolder(
            policyHolder.getFirstName(),
            policyHolder.getLastName(),
            policyHolder.getAge(),
            policyHolder.getSmokingStatus(),
            policyHolder.getHeight(),
            policyHolder.getWeight()
        );
    }

    public static int getPolicyCount() {
        return policyCount;
    }

    public double getPolicyPrice() {

        double basePrice = 600.0;
        double additionalFee = 0.0;

        if (policyHolder.getAge() > 50)
            additionalFee += 75.0;

        if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
            additionalFee += 100.0;

        if (policyHolder.getBMI() > 35)
            additionalFee += 75.0;

        return basePrice + additionalFee;
    }

    @Override
    public String toString() {
        return String.format(
            "Policy Information:\n" +
            "Policy Number: %d\n" +
            "Provider Name: %s\n\n" +
            "%s\n" +
            "Policy Price: $%.2f",
            policyNumber,
            providerName,
            policyHolder,          // ← implicit toString call (PROFESSOR WANTS THIS)
            getPolicyPrice()
        );
    }
}