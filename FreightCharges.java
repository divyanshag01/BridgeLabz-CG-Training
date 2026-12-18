
import java.util.Scanner;

public class FreightCharges {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        int rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
        }

        double base = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        double hazardFee = 0;
        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        double total = base + heavyFee + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            total *= 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
