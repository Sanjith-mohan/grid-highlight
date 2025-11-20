import java.util.*;

public class GridHighlight {

    public static int readInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public static int randomEven() {
        Random r = new Random();
        return (r.nextInt(10) + 1) * 2;
    }

    public static void line(int n) {
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.print("+----");
        }
        System.out.println("+");
    }

    public static void printGrid(int[][] a) {
        int n = a.length;
        System.out.print("     ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d   ", i);
        }
        System.out.println();
        line(n);
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                System.out.printf("| %2d ", a[i][j]);
            }
            System.out.println("|");
            line(n);
        }
    }

    public static int printHighlighted(int[][] a, int x) {
        int n = a.length;
        int count = 0;
        System.out.print("     ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d   ", i);
        }
        System.out.println();
        line(n);
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (a[i][j] == x) {
                    System.out.printf("|[%2d]", a[i][j]);
                    count++;
                } else {
                    System.out.printf("| %2d ", a[i][j]);
                }
            }
            System.out.println("|");
            line(n);
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        while (true) {
            n = readInt(sc, "Enter array size: ");
            if (n > 0) break;
            System.out.println("Enter a positive number.");
        }

        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = randomEven();
            }
        }

        System.out.println("\nGenerated 2D array:\n");
        printGrid(grid);

        int x;
        while (true) {
            x = readInt(sc, "Enter a number to highlight (2–20, even): ");
            if (x >= 2 && x <= 20 && x % 2 == 0) break;
            System.out.println("Enter a valid even number from 2 to 20.");
        }

        System.out.println("\nArray with " + x + " highlighted:\n");
        int c = printHighlighted(grid, x);

        System.out.println("\nNumber " + x + " appeared " + c + " time(s)");
    }
}