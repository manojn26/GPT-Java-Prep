public class Functions {

    static int squareNumber(int num) {
        return num * num;
    }

    int multiplyNumber(int num1, int num2) {
        return num1 * num2;
    }

    public static void main(String[] args) {

        System.out.println(squareNumber(5));
        System.out.println(new Functions().multiplyNumber(4, 6));

    }
}
