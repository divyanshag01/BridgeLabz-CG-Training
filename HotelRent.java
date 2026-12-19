
import java.util.Scanner;

public class HotelRent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double base = 0;

        if (room == 'S') {
            base = 2500;
        } else if (room == 'D') {
            base = 4000;
        } else if (room == 'U') {
            base = 7000;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            base = base + (base * 0.25);
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            base += 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            base += 350;
        }

        double total = base * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", base);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}
