public class Conditions {
    public static void main(String[] args) {
        int age = 18;
        String nationality = "Indian";

        if (age >= 18 && nationality == "Indian") {
            System.out.println("You are eligible for voting");
        } else {
            System.out.println("You are not eligible for voting");
        }

        switch (nationality) {
            case "Indian":
                System.out.println("You are from India");
                break;
            case "America":
                System.out.println("You are from America");
                break;
            default:
                break;
        }
    }
}
