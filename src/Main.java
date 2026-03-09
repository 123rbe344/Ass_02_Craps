import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        Scanner input = new Scanner(System.in);
        String playA = "y";
        while (playA.equalsIgnoreCase("y")) {
            int die1 = r.nextInt(6) + 1;
            int die2 = r.nextInt(6) + 1;
            int sum = die1 + die2;
            System.out.println("Rolled: " + die1 + " + " + die2 + " = " + sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("By By Money");

            } else if (sum == 7 || sum == 11) {
                System.out.println("Base line hit!");

            } else {
                int point = sum;
                System.out.println("Point is " + point);
                boolean roll = true;

                while (roll) {
                    die1 = r.nextInt(6) + 1;
                    die2 = r.nextInt(6) + 1;
                    sum = die1 + die2;
                    System.out.println("Rolled: " + die1 + " + " + die2 + " = " + sum);

                    if (sum == point) {
                        System.out.println("Made the point");
                        roll = false;

                    } else if (sum == 7) {
                        System.out.println("Rolled 7 = lose");
                        roll = false;

                    } else {
                        System.out.println("Trying for point");
                    }
                }
            }
            System.out.print("Again? (y/n)--> ");
            playA = input.next();
        }
        System.out.println("Tip the dealer!");
    }
}
