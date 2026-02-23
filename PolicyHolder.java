public class PolicyHolder {

    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    public PolicyHolder(String firstName, String lastName, int age,
                        String smokingStatus, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    public String getFirstName() { return firstName; }

    public String getLastName() { return lastName; }

    public int getAge() { return age; }

    public String getSmokingStatus() { return smokingStatus; }

    public double getHeight() { return height; }

    public double getWeight() { return weight; }

    public double getBMI() {
        return (weight * 703) / (height * height);
    }

    @Override
    public String toString() {
        return String.format(
            "Policyholder Information:\n" +
            "First Name: %s\n" +
            "Last Name: %s\n" +
            "Age: %d\n" +
            "Smoking Status: %s\n" +
            "Height: %.1f inches\n" +
            "Weight: %.1f pounds\n" +
            "BMI: %.2f",
            firstName, lastName, age, smokingStatus, height, weight, getBMI()
        );
    }
}