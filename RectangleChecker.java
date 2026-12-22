import java.util.Scanner;
public class RectangleChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 coordinates:");
        System.out.print("Bottom-left X1: ");
        int x1 = sc.nextInt();

        System.out.print("Bottom-left Y1: ");
        int y1 = sc.nextInt();

        System.out.print("Top-right X2: ");
        int x2 = sc.nextInt();

        System.out.print("Top-right Y2: ");
        int y2 = sc.nextInt();

        System.out.println("Enter Zone 2 coordinates:");
        System.out.print("Bottom-left X3: ");
        int x3 = sc.nextInt();

        System.out.print("Bottom-left Y3: ");
        int y3 = sc.nextInt();

        System.out.print("Top-right X4: ");
        int x4 = sc.nextInt();

        System.out.print("Top-right Y4: ");
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            int area = width * height;

            System.out.println("Zones Overlap: Yes | Overlap Area: "
                    + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}

