import java.util.Scanner;

class BinaryAdditionOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        StringBuilder sum = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int bit1 = (i >= 0) ? a.charAt(i--) - '0' : 0;
            int bit2 = (j >= 0) ? b.charAt(j--) - '0' : 0;

            int total = bit1 + bit2 + carry;

            sum.append(total % 2);
            carry = total / 2;
        }

        sum.reverse();

        String binary = sum.toString();

        int padding = (3 - binary.length() % 3) % 3;

        for (int k = 0; k < padding; k++) {
            binary = "0" + binary;
        }

        StringBuilder octal = new StringBuilder();

        for (int k = 0; k < binary.length(); k += 3) {
            int digit = Integer.parseInt(binary.substring(k, k + 3), 2);
            octal.append(digit);
        }

        System.out.println("Binary Sum = " + sum);
        System.out.println("Octal Result = " + octal);

        sc.close();
    }
}