/*
   Name: Kakumani, Sahith
   Project: Final
   Due: 12/2/24
   Course: CS 2400-01-f24
   
   Description: 
	This is the main Airport Class that holds the I/O as well as it holds the file reading + methods that use and access the different adts
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AirportApp {
    private static DictionaryInterface<String, String> airportInfo = new Dictionary<>();
    private static GraphInterface<String> airportRoutes = new Graph<>();

    public static void main(String[] args) {
        try {
            initializeAirports();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Airports v0.24f by S. Kakumani");

        while (true) {
            System.out.print("Command? ");
            String command = scanner.nextLine().trim().toUpperCase();

            switch (command) {
                case "Q":
                    queryAirport(scanner);
                    break;
                case "D":

                    findDistance(scanner);
                    break;
                case "H":
                    displayHelp();
                    break;
                case "E":
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid command");
            }
        }
    }

    private static void initializeAirports() throws FileNotFoundException {
        Scanner scnr = new Scanner(new File("US_Airport_Codes.csv"));
        while (scnr.hasNextLine()) {
            String line = scnr.nextLine();
            String[] parts = line.split(",");
            airportInfo.add(parts[0], parts[1]);
            airportRoutes.addVertex(parts[0]);

        }
        Scanner scnr2 = new Scanner(new File("US_Airports_Routes.csv"));
        while (scnr2.hasNextLine()) {
            String line = scnr2.nextLine();
            String[] parts = line.split(",");
            if (parts.length == 3) {
                airportRoutes.addEdge(parts[0], parts[1], Integer.parseInt(parts[2]));
            }
        }
    }

    private static void queryAirport(Scanner scanner) {
        System.out.print("Airport code? ");
        String code = scanner.nextLine().trim().toUpperCase();

        if (airportInfo.getValue(code) != null) {
            System.out.println(airportInfo.getValue(code));
        } else {
            System.out.println("Airport code unknown");
        }
    }

    private static void findDistance(Scanner scanner) {
        System.out.print("Airport codes from to? ");
        String input = scanner.nextLine().trim();
        String[] codes = input.split(" ");
        if (codes.length != 2) {
            System.out.println("Invalid input. Please provide two airport codes.");
            return;
        }
        String from = codes[0].toUpperCase();
        String to = codes[1].toUpperCase();

        StackInterface<String> path = new Stack<>();
        int distance = (int) airportRoutes.getCheapestPath(from, to, path);

        System.out.println("The shortest distance between " + from + " to " + to + " is " + distance + ": ");
        while (!path.isEmpty()) {
            String word = path.pop();
            System.out.println(airportInfo.getValue(word) + " [" + word + "]");
        }
    }

    private static void displayHelp() {
        System.out.println("Q Query the airport information by entering the airport code.");
        System.out.println("D Find the minimum distance between two airports.");
        System.out.println("H Display this message.");
        System.out.println("E Exit.");
    }

}
