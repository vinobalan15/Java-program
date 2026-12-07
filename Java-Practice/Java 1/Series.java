
import java.util.Scanner;

class Series {

    int x, n;

    // Parameterized Constructor
    Series(int x, int n) {
        this.x = x;
        this.n = n;
    }

    void display() {

        double sum = 1.0;

        for (int i = 2; i <= n; i++) {
            sum = sum + (1.0 / Math.pow(x, i));
        }

        System.out.println("Sum of the series = " + sum);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of x: ");
        int x = sc.nextInt();

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        Series obj = new Series(x, n);

        obj.display();

        sc.close();
    }
}
