package FindMyTrain;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.List;
import java.util.Map;

public class SimpleTrainServer {

    public static void main(String[] args) throws Exception {

        // Create server on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/findTrain", new TrainHandler());
        server.setExecutor(null); // default executor
        server.start();

        System.out.println("🚆 Java Server started at http://localhost:8080/findTrain");
    }

    static class TrainHandler implements HttpHandler {

        TrainSystem system;

        public TrainHandler() {
            // Initialize TrainSystem with stations, trains, schedules
            system = new TrainSystem();

            Station station1 = new Station("ST01", "Meerut");
            Station station2 = new Station("ST02", "Delhi");
            Station station3 = new Station("ST03", "Sahanpur");

            Train train1 = new Train("TR01", "Vande Bharat", "Express");
            Train train2 = new Train("TR02", "Rajdhani Express", "Express");
            Train train3 = new Train("TR03", "Intercity", "Passenger");

            Platform p11 = new Platform(1);
            Platform p12 = new Platform(2);
            Platform p13 = new Platform(3);
            Platform p21 = new Platform(1);
            Platform p22 = new Platform(2);
            Platform p23 = new Platform(3);
            Platform p31 = new Platform(1);
            Platform p32 = new Platform(2);
            Platform p33 = new Platform(3);

            station1.setPlatformlist(List.of(p11, p12, p13));
            station2.setPlatformlist(List.of(p21, p22, p23));
            station3.setPlatformlist(List.of(p31, p32, p33));

            system.addstations(station1);
            system.addstations(station2);
            system.addstations(station3);

            system.addtrains(train1);
            system.addtrains(train2);
            system.addtrains(train3);

            system.addschedule(new Schedule(train1, station1, p11, "9:00AM", "9:10AM"));
            system.addschedule(new Schedule(train1, station2, p22, "2:00PM", "2:15PM"));
            system.addschedule(new Schedule(train2, station2, p21, "10:00AM", "10:10AM"));
            system.addschedule(new Schedule(train3, station1, p31, "10:30AM", "10:40AM"));
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            URI uri = exchange.getRequestURI();
            String query = uri.getQuery(); // example: source=Meerut&destination=Delhi

            String source = "";
            String destination = "";

            if (query != null) {
                String[] params = query.split("&");
                for (String p : params) {
                    String[] keyValue = p.split("=");
                    if (keyValue.length == 2) {
                        if (keyValue[0].equals("source")) source = keyValue[1];
                        if (keyValue[0].equals("destination")) destination = keyValue[1];
                    }
                }
            }

            StringBuilder response = new StringBuilder();

            if (source.isEmpty() || destination.isEmpty()) {
                response.append("Please enter both source and destination");
            } else {
                Map<Train, List<Schedule>> result = system.getMyTrain(source, destination);

                if (result.isEmpty()) {
                    response.append("No trains found");
                } else {
                    for (Train train : result.keySet()) {
                        response.append("Train: ").append(train.getTrainName()).append("\n");
                        for (Schedule s : result.get(train)) {
                            response.append(
                                            "Station: ").append(s.getStation().getStationname())
                                    .append(" | Arrival: ").append(s.getArrivaltime())
                                    .append(" | Departure: ").append(s.getDeparturetime())
                                    .append(" | Platform: ").append(s.getPlatform().getPlatformnumber())
                                    .append("\n");
                        }
                        response.append("\n");
                    }
                }
            }

            // ✅ Allow cross-origin requests so frontend can access
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, response.toString().getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.toString().getBytes());
            os.close();
        }
    }
}
