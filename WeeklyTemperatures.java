
// Develop a Java program that will store data in the 
// form of daily average temperatures for one week.
//  Store the day and average temperature in two 
// different arraylists. Your program should prompt the user 
// for the day of the week (Monday through Sunday) and display 
// both the day and temperature for each day. If "week" is 
// entered, the output for your program should provide the 
// temperature for each day and the weekly average. Use the 
// looping and decision constructs in combination with the 
// arrays to complete this assignment.

import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {

    public static void main(String[] args) {

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();


        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");


        temperatures.add(70.5);
        temperatures.add(72.0);
        temperatures.add(68.4);
        temperatures.add(75.2);
        temperatures.add(73.6);
        temperatures.add(77.1);
        temperatures.add(69.8);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a day of the week (Monday-Sunday) or type 'week':");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("week")) {

            double total = 0;

            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                total += temperatures.get(i);
            }

            double average = total / temperatures.size();
            System.out.println("Weekly Average Temperature: " + average + "°F");

        } else {

            boolean found = false;

            for (int i = 0; i < days.size(); i++) {
                if (input.equalsIgnoreCase(days.get(i))) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Invalid day entered.");
            }
        }

        scanner.close();
    }
}