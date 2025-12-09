import java.util.Scanner;

public class Task {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String guestList = "Guests' list: ";
        String moreGuests = "yes";

        do {
            System.out.println("Please enter the guest's name:");
            String name = input.nextLine();

            if (!guestList.contains(name)) {
                if (guestList.equals("Guests' list: ")) {
                    guestList += name;
                } else {
                    guestList += ", " + name;
                }
            }

            System.out.println("Do you want to enter another guest's name?");
            moreGuests = input.nextLine();

        } while (moreGuests.equalsIgnoreCase("yes"));

        System.out.println(guestList);

    }
}