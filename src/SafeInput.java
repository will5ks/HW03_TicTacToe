import java.util.Scanner;

public class SafeInput {
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retRanInt = 0;
        boolean validRanInt = false;
        String trash;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retRanInt = pipe.nextInt();
                if (retRanInt >= low && retRanInt <= high) {
                    validRanInt = true;
                } else {
                    trash = pipe.nextLine();
                    System.out.println("\nInvalid input: " + retRanInt);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("\nInvalid input: " + trash);
            }
        } while (!validRanInt);
        pipe.nextLine();
        return retRanInt;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        boolean retYN = false;
        String input;
        boolean validInput = false;
        do {
            System.out.print("\n" +prompt + ": ");
            input = pipe.next();
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                retYN = true;
                validInput = true;
            } else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                validInput = true;
            } else {
                System.out.println("\nInvalid input: " + input);
            }
        } while (!validInput);
        pipe.nextLine();
        return retYN;
    }

}
