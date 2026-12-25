import java.util.Random;
import java.util.Scanner;

public class RandomDemo {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1; // So ngau nhien tu 1 den 100
        int guess;
        int attempts = 0;

        System.out.println("=== TRO CHOI DOAN SO ===");
        System.out.println("May tinh da chon mot so tu 1 den 100.");

        do {
            System.out.print("Nhap du doan cua ban: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Vui long nhap mot so nguyen: ");
                scanner.next();
            }

            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("So ban doan nho hon dap an.");
            } else if (guess > secretNumber) {
                System.out.println("So ban doan lon hon dap an.");
            } else {
                System.out.println("Chinh xac! Ban da doan dung sau " + attempts + " lan.");
            }
        } while (guess != secretNumber);

        scanner.close();
    }
}
