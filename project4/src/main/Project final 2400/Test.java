import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Test {
    private static DictionaryInterface<String, String> airportInfo = new Dictionary<>();
    private static GraphInterface<String> airportRoutes = new Graph<>();

    public static void main(String[] args) throws FileNotFoundException {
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
        System.out.println("ATL: " + airportInfo.getValue("ATL"));
        System.out.println("LAX: " + airportInfo.getValue("LAX"));
        System.out.println("ORD: " + airportInfo.getValue("ORD"));
        System.out.println("DFW: " + airportInfo.getValue("DFW"));
        System.out.println("DEN: " + airportInfo.getValue("DEN"));
        System.out.println("JFK: " + airportInfo.getValue("JFK"));
        System.out.println("SFO: " + airportInfo.getValue("SFO"));
        System.out.println("SEA: " + airportInfo.getValue("SEA"));
        System.out.println("LAS: " + airportInfo.getValue("LAS"));
        System.out.println("MCO: " + airportInfo.getValue("MCO"));
        System.out.println("CLT: " + airportInfo.getValue("CLT"));
        System.out.println("PHX: " + airportInfo.getValue("PHX"));
        System.out.println("MIA: " + airportInfo.getValue("MIA"));
        System.out.println("IAH: " + airportInfo.getValue("IAH"));
        System.out.println("BOS: " + airportInfo.getValue("BOS"));
        System.out.println("MSP: " + airportInfo.getValue("MSP"));
        System.out.println("DTW: " + airportInfo.getValue("DTW"));
        System.out.println("PHL: " + airportInfo.getValue("PHL"));
        System.out.println("LGA: " + airportInfo.getValue("LGA"));
        System.out.println("FLL: " + airportInfo.getValue("FLL"));
        System.out.println("BWI: " + airportInfo.getValue("BWI"));
        System.out.println("SLC: " + airportInfo.getValue("SLC"));
        System.out.println("DCA: " + airportInfo.getValue("DCA"));
        System.out.println("SAN: " + airportInfo.getValue("SAN"));
        System.out.println("MDW: " + airportInfo.getValue("MDW"));
        System.out.println("TPA: " + airportInfo.getValue("TPA"));
        System.out.println("HNL: " + airportInfo.getValue("HNL"));
        System.out.println("DAL: " + airportInfo.getValue("DAL"));
        System.out.println("PDX: " + airportInfo.getValue("PDX"));
        System.out.println("STL: " + airportInfo.getValue("STL"));


    }
}
