import java.util.Scanner;

public class PermissionCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        boolean view = (code & 1) != 0;
        boolean edit = (code & 2) != 0;
        boolean delete = (code & 4) != 0;

        System.out.println("Code " + code
                + " -> View: " + (view ? "Yes" : "No")
                + " | Edit: " + (edit ? "Yes" : "No")
                + " | Delete: " + (delete ? "Yes" : "No"));

        sc.close();
    }
}