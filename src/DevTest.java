import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);
    String phone = getRegExString(in, "Enter your phone number", "^\\d{3}-\\d{3}-\\d{4}$");
    System.out.println("You entered: " + phone);
}

public static String getRegExString(Scanner pipe, String prompt, String regEx)
{
    String input = "";
    boolean done = false;

    do {
        System.out.print("\n" + prompt + ": ");
        input = pipe.nextLine();

        if (input.matches(regEx)) {
            done = true;
        } else {
            System.out.println(input + " is not in the right format, try again.");
        }

    } while (!done);

    return input;
}