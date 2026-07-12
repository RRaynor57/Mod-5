import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperature {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ArrayList containing the days of the week
        ArrayList<String> days = new ArrayList<>();

        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // ArrayList containing the average temperature for each day
        ArrayList<Double> temperatures = new ArrayList<>();

        temperatures.add(72.5);
        temperatures.add(74.0);
        temperatures.add(76.5);
        temperatures.add(71.0);
        temperatures.add(69.5);
        temperatures.add(73.0);
        temperatures.add(75.5);

        String checkAnotherDay;

        do {
            // Ask the user to enter a day or the word "week"
            System.out.print(
                    "Enter a day of the week or enter \"week\": ");

            String userChoice = input.nextLine();

            // Display the entire week and calculate the average
            if (userChoice.equalsIgnoreCase("week")) {

                double totalTemperature = 0;

                System.out.println("\nWeekly Temperatures");
                System.out.println("-------------------");

                for (int i = 0; i < days.size(); i++) {

                    System.out.println(
                            days.get(i) + ": "
                                    + temperatures.get(i)
                                    + " degrees");

                    totalTemperature =
                            totalTemperature + temperatures.get(i);
                }

                double weeklyAverage =
                        totalTemperature / temperatures.size();

                System.out.printf(
                        "%nWeekly Average Temperature: "
                                + "%.2f degrees%n",
                        weeklyAverage);

            } else {

                boolean dayFound = false;

                // Search for the day entered by the user
                for (int i = 0; i < days.size(); i++) {

                    if (userChoice.equalsIgnoreCase(days.get(i))) {

                        System.out.println(
                                "\nDay: " + days.get(i));

                        System.out.println(
                                "Average Temperature: "
                                        + temperatures.get(i)
                                        + " degrees");

                        dayFound = true;
                        break;
                    }
                }

                // Display an error message if no day was found
                if (!dayFound) {

                    System.out.println(
                            "Invalid entry. Please enter Monday "
                                    + "through Sunday or \"week\".");
                }
            }

            // Ask whether the user wants to check another day
            System.out.print(
                    "\nWould you like to check another day? "
                            + "Enter yes or no: ");

            checkAnotherDay = input.nextLine();

            System.out.println();

        } while (checkAnotherDay.equalsIgnoreCase("yes"));

        System.out.println("Program ended. Goodbye!");

        input.close();
    }
}