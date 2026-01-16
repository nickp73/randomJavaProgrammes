import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        int firstNum = scanner.nextInt();

        int maxDivBy4 = Integer.MIN_VALUE;
        int count = 0;
        boolean found = false;

        while (count < firstNum) {
            int currentNum = scanner.nextInt();

            if (currentNum % 4 == 0) {
                if (currentNum > maxDivBy4) {
                    maxDivBy4 = currentNum;
                }
                found = true;

            }
            count++;

        }
        if (found) {
            System.out.println("The maximum divisible by 4 is: " + maxDivBy4);
        } else {
            System.out.println("No number divisible by 4 found.");
        }
        scanner.close();
    }

}