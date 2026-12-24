public class PascalTriangle {
    public static void main(String[] args) {

        int n = 5;
        int[] prev = {1};

        for (int i = 0; i < n; i++) {

            int[] curr = new int[i + 1];

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    curr[j] = 1;
                } else {
                    curr[j] = prev[j - 1] + prev[j];
                }

                System.out.print(curr[j] + " ");
            }

            System.out.println();
            prev = curr;
        }
    }
}