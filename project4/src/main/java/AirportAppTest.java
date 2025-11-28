import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AirportAppTest {

    public static void main(String[] args) throws FileNotFoundException {
        File airportCodes = new File("US_Airport_Codes.csv");
        File airportRoutes = new File("US_Airports_Routes.csv");
        Scanner airportCodesScanner = new Scanner(airportCodes);
        Scanner inputScanner = new Scanner(System.in);
        Scanner routesScanner = new Scanner(airportRoutes);
        DictionaryInterface<String, String> airportCodeDictionary = new HashedDictionary<>(136);
        GraphInterface<String> airportRouteGraph = new Graph<>();
        StackInterface<VertexInterface<String>> airportCodeStack = new ArrayStack<>();

        while (airportCodesScanner.hasNextLine()) {
            String airportCode = airportCodesScanner.nextLine();
            String[] split = airportCode.split(",");
            airportCodeDictionary.add(split[0], split[1]);
            airportRouteGraph.addVertex(split[0]);
        }

        while (routesScanner.hasNextLine()) {
            String[] airportRoute = routesScanner.nextLine().split(",");
            if (airportRoute.length == 3) {
                airportRouteGraph.addEdge(airportRoute[0], airportRoute[1], Double.parseDouble(airportRoute[2]));
            }
        }

        Boolean edgeExists = airportRouteGraph.hasEdge("LAX", "PHX");
        System.out.println(edgeExists);
    }
}
