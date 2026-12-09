public class Question3 {
    public static void main(String[] args) {
        String value = "123abc";

        try {
            int number = Integer.parseInt(value);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: The string is not a valid integer.");
        }
    }
}
