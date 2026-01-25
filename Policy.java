public class Policy
{
    // Attributes
    private int policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    // No-arg constructor
    public Policy()
    {
        policyNumber = 0;
        providerName = "";
        firstName = "";
        lastName = "";
        age = 0;
        smokingStatus = "";
        height = 0.0;
        weight = 0.0;
    }

    // Arg constructor
    public Policy(int policyNumber, String providerName, String firstName,
                  String lastName, int age, String smokingStatus,
                  double height, double weight)
    {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    // Getters
    public int getPolicyNumber()
    {
        return policyNumber;
    }

    public String getProviderName()
    {
        return providerName;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public int getAge()
    {
        return age;
    }

    public String getSmokingStatus()
    {
        return smokingStatus;
    }

    public double getHeight()
    {
        return height;
    }

    public double getWeight()
    {
        return weight;
    }

    // BMI calculation (no stale data)
    public double calculateBMI()
    {
        return (weight * 703) / (height * height);
    }

    // Policy price calculation (no stale data)
    public double calculatePolicyPrice()
    {
        final double BASE_FEE = 600.0;
        double totalFee = BASE_FEE;

        if (age > 50)
        {
            totalFee += 75.0;
        }

        if (smokingStatus.equalsIgnoreCase("smoker"))
        {
            totalFee += 100.0;
        }

        double bmi = calculateBMI();
        if (bmi > 35)
        {
            totalFee += (bmi - 35) * 20;
        }

        return totalFee;
    }
}
