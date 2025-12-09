public class Task {
    public static void main(String[] args) {

        String firstName = "John";
        String lastName = "Smith";
        String company = "amazon";
        String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@" + company.toLowerCase() + ".com";
        System.out.println("Email:");
        System.out.println(email);

    }
}