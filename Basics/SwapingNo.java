
class SwapingNo {

    // Code for swapping two numbers
    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping a = " + a);
        System.out.println("After swapping b = " + b);
    }
}
