import java.util.Scanner;

public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Employee emp = Employee.readEmployeeDetails(sc);

        System.out.println();
        emp.showDetails();
        System.out.println("Valid ID: " + Employee.validateID(String.valueOf(emp.id)));
        System.out.println();
        emp.trainingModule.showModule();


        int baseBonus = 5000;
        System.out.println("\nBonus (base " + baseBonus + "): " + emp.calculateBonus(baseBonus));
        System.out.println("Bonus (base " + baseBonus + ", rating 5): " + emp.calculateBonus(baseBonus, 5));


        System.out.println();
        System.out.print("Enter a sentence to reverse: ");

        String sentence = sc.nextLine();

        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + StringAnalyzer.reverseSentence(sentence));

        StringAnalyzer.demonstrateStringMethods();


        System.out.println();
        System.out.print("Enter number of training scores: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        System.out.println("Enter " + n + " training scores:");
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int sum = 0, max = scores[0], min = scores[0];
        System.out.print("Scores: ");
        for (int score : scores) {
            System.out.print(score + " ");
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }
        double avg = (double) sum / n;
        System.out.printf("\nAverage: %.1f | Max: %d | Min: %d\n", avg, max, min);

        // 2D multiplication table 3x3
        System.out.println("\nMultiplication Table:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }


        if (args.length == 3) {
            try {
                int a1 = Integer.parseInt(args[0]);
                int a2 = Integer.parseInt(args[1]);
                int a3 = Integer.parseInt(args[2]);
                System.out.println("\nSum from args: " + (a1 + a2 + a3));
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid command-line arguments. Provide 3 integers.");
            }
        } else {
            System.out.println("\nPlease provide exactly 3 integers as command-line arguments for sum.");
        }

        sc.close();
    }
}
