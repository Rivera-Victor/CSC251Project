import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Project_Victor_Rivera {

    public static void main(String[] args) throws Exception {

        File file = new File("PolicyInformation.txt");
        Scanner inputFile = new Scanner(file);

        ArrayList<Policy> policies = new ArrayList<>();

        while (inputFile.hasNext()) {

            int policyNumber = Integer.parseInt(inputFile.nextLine());
            String providerName = inputFile.nextLine();
            String firstName = inputFile.nextLine();
            String lastName = inputFile.nextLine();
            int age = Integer.parseInt(inputFile.nextLine());
            String smokingStatus = inputFile.nextLine();
            double height = Double.parseDouble(inputFile.nextLine());
            double weight = Double.parseDouble(inputFile.nextLine());

            PolicyHolder holder = new PolicyHolder(
                firstName, lastName, age, smokingStatus, height, weight
            );

            policies.add(new Policy(policyNumber, providerName, holder));
        }

        inputFile.close();

        int smokerCount = 0;
        int nonSmokerCount = 0;

        for (Policy policy : policies) {

            // Implicit toString call (Step 6)
            System.out.println(policy);
            System.out.println();

            if (policy.getPolicyHolder().getSmokingStatus().equalsIgnoreCase("smoker"))
                smokerCount++;
            else
                nonSmokerCount++;
        }

        System.out.println("Total Policies Created: " + Policy.getPolicyCount());
        System.out.println("Smokers: " + smokerCount);
        System.out.println("Non-Smokers: " + nonSmokerCount);
    }
}