import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class InspectionTracker {
    ArrayList<Aircraft> aircraftList = new ArrayList<>();
    ArrayList<Report> reportList = new ArrayList<>();
    public static void main(String[] args) {
        // Code for the InspectionTracker application
        String rootStr = System.getProperty("user.dir");
        String fileStr = rootStr + "/fleet.csv";
        InspectionTracker tracker = new InspectionTracker();
        try(BufferedReader br = new BufferedReader(new FileReader(fileStr))) {
            br.readLine();

            String line;
            int i = 2;
            while((line = br.readLine()) != null){
                int errors = tracker.validateAircraftData(line);
                if (errors != 0) {
                    tracker.reportList.add(new Report(i, errors, line));
                } else {
                    tracker.createAircraft(line);
                }
                i++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        for (int i = 0; i < tracker.reportList.size(); i++) {
            System.out.println(tracker.reportList.get(i));
        }
        for (int i = 0; i < tracker.aircraftList.size(); i++) {
            System.out.println(tracker.aircraftList.get(i));
        }
    }

    public void createAircraft(String rawData) {
        // Code to read data from the CSV file
        String cleanData = rawData.replaceAll("\\s+", "").toUpperCase();
        String[] info = cleanData.split(",");
        String tailNumber = info[0];
        double hours = Double.parseDouble(info[1]);
        double inspection = Double.parseDouble(info[2]);
        LocalDate checkup = LocalDate.parse(info[3]);

        aircraftList.add(new Aircraft(tailNumber, hours, inspection, checkup));
    }

    public int validateAircraftData(String rawData) {
        // Code to validate the aircraft data
        String[] info = rawData.split(",");

        if (info.length != 4) {
            return 1; // Error #1: Incorrect number of fields
        }

        try {
            Double.parseDouble(info[1]);
        } catch (NumberFormatException e) {
            return 2; // Error #2: Invalid flight hours
        }

        try {
            Double.parseDouble(info[2]);
        } catch (NumberFormatException e) {
            return 3; // Error #3: Invalid inspection time
        }

        try {
            LocalDate.parse(info[3]);
        } catch (Exception e) {
            return 4; // Error #4: Invalid last inspection date
        }

        try {
            if (Double.parseDouble(info[2]) > Double.parseDouble(info[1])) {
                return 5; // Error #5: Invalid inspection time (greater than flight hours)
            }
        } catch (NumberFormatException e) {
            return 3; // Error #3: Invalid inspection time
        }

        return 0; // No errors
    }
}
