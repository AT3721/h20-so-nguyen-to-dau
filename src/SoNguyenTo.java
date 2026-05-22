import java.util.Scanner;

public class SoNguyenTo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = sc.nextInt();

        int cnt = 0;
        int number = 2;
        String output = "";

        while (cnt < num) {
            boolean check = true;

            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    check = false;
                    break;
                }
            }

            if (check) {
                output += number + " ";
                cnt++;
            }
            number++;
        }
            System.out.println("The first " + num + " prime numbers are: \n" + output);
    }
}
