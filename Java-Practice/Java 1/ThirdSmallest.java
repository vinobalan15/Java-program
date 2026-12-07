class ThirdSmallest {
    public static void main(String[] args) {
        int a[] = {50, 10, 30, 80, 20};

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < a.length; i++) {
            if (a[i] < first) {
                third = second;
                second = first;
                first = a[i];
            } 
            else if (a[i] < second && a[i] != first) {
                third = second;
                second = a[i];
            } 
            else if (a[i] < third && a[i] != second && a[i] != first) {
                third = a[i];
            }
        }

        if (third == Integer.MAX_VALUE) {
            System.out.println("Third smallest does not exist");
        } else {
            System.out.println("Third smallest = " + third);
        }
    }
}