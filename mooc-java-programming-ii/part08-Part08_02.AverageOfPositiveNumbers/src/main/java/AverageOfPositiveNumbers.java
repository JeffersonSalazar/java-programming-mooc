
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int howMany = 0;

        while (true) {
            int number = Integer.valueOf(scanner.nextLine());

            if (number == 0) {
                break;
            }

            if (number > 0) {
                sum += number;
                howMany++;
            }
        }

        double average = (double) sum / howMany;
        if ((sum == 0 && howMany == 0)) {
            System.out.println("Cannot calculate the average");
        } else {
            System.out.println(average);
        }

    }
}
