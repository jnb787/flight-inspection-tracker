import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class InspectionTracker {
    ArrayList<Aircraft> aircraftList = new ArrayList<>();
    public static void main(String[] args) {
        // Code for the InspectionTracker application
        String filePath = "C://Users//jnb06//flight-inspection-tracker//fleet.csv";
        InspectionTracker tracker = new InspectionTracker();
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String header = br.readLine();

            String line;
            while((line = br.readLine()) != null){
                tracker.createAircraft(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        for (int i = 0; i < tracker.aircraftList.size(); i++) {
            System.out.print(tracker.printAircraftStatus(tracker.aircraftList.get(i)));
        }
    }

    public void createAircraft(String rawData) {
        // Code to read data from the CSV file
        String[] info = rawData.split(",");

        String upperTailNumber = info[0].toUpperCase();
        String tailNumber = upperTailNumber.replace(" ", "");

        double hours = Double.parseDouble(info[1]);

        double inspection = Double.parseDouble(info[2]);

        LocalDate checkup = LocalDate.parse(info[3]);

        aircraftList.add(new Aircraft(tailNumber, hours, inspection, checkup));
    }
   
    public String printAircraftStatus(Aircraft plane) {
        String due;
        String dueSoon;

        if (plane.isInspectionOverdue()) due = "Yes";
        else due = "No";
        
        if (plane.isInspectionDueSoon()) dueSoon = "Yes";
        else dueSoon = "No";

        return "Tail #: " + plane.getTail() + " | Inspection Due: " + due + " | Inspection Due Soon: " + dueSoon + "\n";
    }
}
