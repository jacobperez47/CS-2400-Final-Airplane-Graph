//
//      Name:       Perez, Jacob
//      Project:    3
//      Due:        12/03
//      Course: cs-2400-01-f24
//      Description: allows user to search for airport codes and finds shortest path between two airports

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AirportApp {

    public static void main(String[] args) throws FileNotFoundException {

        File airportCodes = new File("US_Airport_Codes.csv");
        File airportRoutes = new File("US_Airports_Routes.csv");
        Scanner airportCodesScanner = new Scanner(airportCodes);
        Scanner inputScanner = new Scanner(System.in);
        Scanner routesScanner = new Scanner(airportRoutes);
        DictionaryInterface<String, String> airportCodeDictionary = new HashedDictionary<>(136);
        GraphInterface<String> airportRouteGraph = new Graph<>();

        while (airportCodesScanner.hasNextLine()) {
            String airportCode = airportCodesScanner.nextLine();
            String[] split = airportCode.split(",");
            airportCodeDictionary.add(split[0], split[1]);
            airportRouteGraph.addVertex(split[0]);
        }

        while (routesScanner.hasNextLine()) {
            String[] airportRoute = routesScanner.nextLine().split(",");
            airportRouteGraph.addEdge(airportRoute[0], airportRoute[1], Double.parseDouble(airportRoute[2]));
        }

        System.out.println("Airports v0.24f by J. Perez \n");
        System.out.print("Command? ");
        String command = inputScanner.next();
        while (!command.equals("E")) {

            switch (command) {
                case "Q" -> {
                    System.out.println("Airport code?");
                    String airportCode = inputScanner.next();
                    String airport = airportCodeDictionary.getValue(airportCode).toUpperCase();
                    if (airportCodeDictionary.getValue(airportCode) == null) {
                        System.out.println("Airport code unknown");
                    } else {
                        System.out.println(airport);
                    }
                    System.out.print("Command? ");
                    command = inputScanner.next();
                }
                case "D" -> {
                    System.out.println("Airport codes from to?");
                    String begin = inputScanner.next().toUpperCase();
                    String end = inputScanner.next().toUpperCase();
                    if ((airportCodeDictionary.getValue(begin) == null) || (airportCodeDictionary.getValue(end) == null)) {
                        System.out.println("Airport code not found");
                    } else {
                        StackInterface<String> airportCodeStack = new ArrayStack<>();
                        double cost = airportRouteGraph.getCheapestPath(begin, end, airportCodeStack);
                        if (cost == 0) {
                            System.out.println("No path found");
                        } else {
                            System.out.println("The shortest distance between " + begin + " and " + end + " is " + cost + ":");
                            while (!airportCodeStack.isEmpty()) {
                                String vertex = airportCodeStack.pop();
                                System.out.println(airportCodeDictionary.getValue(vertex) + " " + "[" + vertex + "]");
                            }
                        }
                    }
                    System.out.print("Command? ");
                    command = inputScanner.next();
                }
                case "H" -> {
                    System.out.println("Q Query the airport information by entering the airportCode.");
                    System.out.println("D Find the minimum distance between two airports.");
                    System.out.println("H Display this message.");
                    System.out.println("E Exit");
                    System.out.print("Command? ");
                    command = inputScanner.next();
                }
                default -> {
                    System.out.println("Invalid command");
                    System.out.print("Command? ");
                    command = inputScanner.next();
                }
            }
        }
    }
}
