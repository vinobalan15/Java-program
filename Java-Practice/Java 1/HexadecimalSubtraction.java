import java.util.Scanner;

class HexadecimalSubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal value: ");
        String a = sc.next();

        System.out.print("Enter second hexadecimal value: ");
        String b = sc.next();

        int num1 = 0;
        int num2 = 0;

        for (int i = 0; i < a.length(); i++) {
            char ch = Character.toUpperCase(a.charAt(i));

            int digit;
            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else {
                digit = ch - 'A' + 10;
            }

            num1 = num1 * 16 + digit;
        }

        for (int i = 0; i < b.length(); i++) {
            char ch = Character.toUpperCase(b.charAt(i));

            int digit;
            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else {
                digit = ch - 'A' + 10;
            }

            num2 = num2 * 16 + digit;
        }

        int result = num1 - num2;

        System.out.println("Decimal Result = " + result);

        sc.close();
    }
}