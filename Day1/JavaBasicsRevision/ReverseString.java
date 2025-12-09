public class ReverseString {
    void reverse(String name) {
        String reverse = "";
        for (int i = 0; i < name.length(); i++) {
            reverse = name.charAt(i) + reverse;
        }
        System.out.println(reverse);
    }

    public static void main(String[] args) {
        String name = "Manoj";
        new ReverseString().reverse(name);

    }
}
