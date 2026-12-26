public class Report {
    private int lineNumber;
    private int reason;
    private String rawRow;

    public Report(int lineNumber, int reason, String rawRow) {
        // Constructor for the Report class
        this.lineNumber = lineNumber;
        this.reason = reason;
        this.rawRow = rawRow;
    }

    private String getReason(int reason) {
        // Code to get the reason for the report
        switch (reason) {
            case 1:
                return "Incorrect number of fields";
            case 2:
                return "Invalid flight hours";
            case 3:
                return "Invalid inspection time";
            case 4:
                return "Invalid last inspection date";
            case 5:
                return "Invalid inspection time (greater than flight hours)";
            default:
                return "Unknown error";
        }
    }

    public String toString() {
        return "Line Number: " + lineNumber + " | Reason(s): " + getReason(reason) + " | Raw Row: " + rawRow + "\n";
    }
}
