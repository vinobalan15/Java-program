class LeftRightShiftOR {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        int result = a | b;

        System.out.println("OR result = " + result);
        System.out.println("Left shift = " + (result << 1));
        System.out.println("Right shift = " + (result >> 1));
    }
}