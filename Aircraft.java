import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public class Aircraft {
    private String tail;
    private double flightHours;
    private double inspectionTime;
    private LocalDate lastInspectionDate;
    private LocalDate today = LocalDate.of(2027, 1, 4);

    public Aircraft(String tail, double flightHours, double inspectionTime, LocalDate lastInspectionDate) {
        // Constructor for the Aircraft class
        this.tail = tail;
        this.flightHours = flightHours;
        this.inspectionTime = inspectionTime;
        this.lastInspectionDate = lastInspectionDate;
    }

    private double getInspectionHour() {
        return inspectionTime + 100;
    }

    private LocalDate getAnnualDay() {
        LocalDate yearAfter = lastInspectionDate.plusYears(1);
        return yearAfter.with(TemporalAdjusters.lastDayOfMonth());
    }


    public String getTail() {
        return tail;
    }

    public boolean isInspectionOverdue() {
        // Check if the aircraft is due for inspection
        if (getInspectionHour() < flightHours || today.isAfter(getAnnualDay()) || today.isEqual(getAnnualDay())) return true;
        else return false;
    }

    public boolean isInspectionDueSoon() {
        // Check if the aircraft is due for inspection soon
        if (!isInspectionOverdue()) {
            if (getInspectionHour() - 10 < flightHours || today.isAfter(getAnnualDay().minusDays(30)) || today.isEqual(getAnnualDay().minusDays(30))) return true;
            else return false;
        }
        return false;
    }

    public String toString() {
        String due;
        String dueSoon;

        if (isInspectionOverdue()) due = "Yes";
        else due = "No";
        
        if (isInspectionDueSoon()) dueSoon = "Yes";
        else dueSoon = "No";

        return "Tail #: " + getTail() + " | Inspection Due: " + due + " | Inspection Due Soon: " + dueSoon + "\n";
    }
}
