import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;

public class Tests {
    
    @Test
    public void testAircraftInspectionOverdue() {
        Aircraft aircraft = new Aircraft("N12345", 150.0, 40.0, LocalDate.of(2026, 1, 1));
        assertEquals(true, aircraft.isInspectionOverdue());
    }

    @Test
    public void testAircraftInspectionDueSoon() {
        Aircraft aircraft = new Aircraft("N12345", 135.0, 40.0, LocalDate.of(2026, 12, 1));
        assertEquals(true, aircraft.isInspectionDueSoon());
    }

    @Test
    public void testAircraftInspectionNotDue() {
        Aircraft aircraft = new Aircraft("N12345", 50.0, 40.0, LocalDate.of(2026, 3, 1));
        assertEquals(false, aircraft.isInspectionOverdue());
        assertEquals(false, aircraft.isInspectionDueSoon());
    }

    @Test
    public void testReportToString() {
        Report report = new Report(1, 2, "N12345,150.0,40.0,2026-01-01");
        String expectedOutput = "Line Number: 1 | Reason(s): Invalid flight hours | Raw Row: N12345,150.0,40.0,2026-01-01\n";
        assertEquals(expectedOutput, report.toString());
    }

    @Test
    public void testAircraftToString() {
        Aircraft aircraft = new Aircraft("N12345", 150.0, 40.0, LocalDate.of(2026, 1, 1));
        String expectedOutput = "Tail #: N12345 | Inspection Due: Yes | Inspection Due Soon: No\n";
        assertEquals(expectedOutput, aircraft.toString());
    }

    @Test
    public void testTenHourInspectionDueSoon() {
        Aircraft aircraft = new Aircraft("N12345", 90.0, 80.0, LocalDate.of(2026, 1, 1));
        assertEquals(true, aircraft.isInspectionDueSoon());
    }
}
