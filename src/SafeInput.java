import java.util.Scanner;

public class SafeInput {
    //static Method Definitions Go Here
    //Are Called With SafeInput.METHODNAME()

    /**
     * A method that prompts for and returns a string response ith at least one character
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @return a non-empty string
     */

    public static String getNonZeroLenString(Scanner pipe, String prompt) {

        String retString = "";


        do {
            System.out.print(prompt);
            retString = pipe.nextLine();

            if (retString.isEmpty()) {
                System.out.println("You must enter at least one character ");
            }
        }
        while (retString.isEmpty());

        return retString;
    }


    /**
     * A method that prompts for and returns an integer
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @return any integer value
     */

    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean validInt = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline from the buffer
                validInt = true;
            } else {
                pipe.nextLine();
                System.out.println("Invalid Input");
                System.out.println("You must enter an integer");
                System.out.println("Please try again");
            }
        }
        while (!validInt);

        return retInt;
    }

    /**
     * A method that prompts for and returns a double
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @return any double value
     */

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean validDouble = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear the newline from the buffer
                validDouble = true;
            } else {
                pipe.nextLine();
                System.out.println("Invalid Input");
                System.out.println("You must enter a valid double value.");
                System.out.println("Please try again");
            }
        }
        while (!validDouble);
        return retDouble;

    }

    /**
     * A method that prompts for and returns an integer within a range
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @param low    the lowest integer value allowed
     * @param high   the highest integer value allowed
     * @return any integer value
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retRangedInt = 0;
        boolean validInt = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retRangedInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline from the buffer
                if (retRangedInt >= low && retRangedInt <= high) {
                    validInt = true;
                } else {
                    System.out.println("You must enter an integer between " + low + " and " + high);
                }
            } else {
                pipe.nextLine();
                System.out.println("Invalid Input");
                System.out.println("You must enter an integer");
                System.out.println("Please try again");
            }
        }
        while (!validInt);

        return retRangedInt;
    }

    /**
     * A method that prompts for and returns a double within a range
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @param low    the lower parameter
     * @param high   the upper parameter
     * @return any double value in range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        boolean validDouble = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " to " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextDouble();
                if (retVal > low && retVal < high) {
                    validDouble = true;
                } else {
                    System.out.println("Invalid Input.");
                    System.out.println("Please try again.");
                    System.out.println("You must enter a double between " + low + " and " + high);
                }
            } else {
                pipe.nextLine();
                System.out.println("Invalid Input");
                System.out.println("You must enter a valid double value.");
            }
        }
        while (!validDouble);
        return retVal;
    }

    /**
     * A method that prompts for and returns a equivlent boolean value (true or false)
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @return a boolean value
     */
    public static boolean getYNConfirmation(Scanner pipe, String prompt) {
        boolean retVal = false;
        boolean done = false;
        String response = "";
        do {
            System.out.print("\n" + prompt + " (Y/N): ");
            response = pipe.nextLine().trim().toUpperCase();// trim and convert to uppercase
            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("Invalid Input");
                System.out.println("Please try again and enter Y or N");
                done = false;
            }
        }
        while (!done);
        return retVal;
    }

    /**
     * A method that prompts for and returns a string that matches a regular expression
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     * @param regex  the regular expression to match to the input
     * @return a string that matches the regular expression
     */
    public static String getRegExString(Scanner pipe, String prompt, String regex) {
        String retString = "";
        boolean validString = false;
        do {
            System.out.print("\n" + prompt + "[: " + regex + "]: ");
            retString = pipe.nextLine();
            if (!retString.matches(regex)) {
                System.out.println("Please enter a valid string" + regex);

            } else {
                validString = true;
            }
        }
        while (!validString);
        return retString;
    }


    /**
     * A method that prints a pretty header to the console
     *
     * @param pipe   the Scanner to use for input
     * @param prompt the prompt to display to the user
     */

    public static void PrettyHeader(Scanner pipe, String prompt) {
        String msg = "";
        int maxMsgLength = 54;
        do {
            System.out.print(prompt);
            msg = pipe.nextLine();
            if (maxMsgLength < msg.length()) {
                System.out.println("Your message is too long");
                msg = "";
            }

        }
        while (msg.isEmpty());

        int totalWidth = 60;
        int sideAsterisks = 3;
        int innerWidth = totalWidth - (sideAsterisks * 2);

        int left = (innerWidth - msg.length()) / 2;
        int right = innerWidth - msg.length() - left + 1;


        for (int i = 0; i <= totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();

        System.out.println("***" + " ".repeat(left) + msg + " ".repeat(right) + "***");

        for (int i = 0; i <= totalWidth; i++) {
            System.out.print("*");
        }
    }
}