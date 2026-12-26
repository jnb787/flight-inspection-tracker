# Flight Inspection Tracker

A Java command-line program that reads aircraft records from a CSV file and flags which planes are overdue or coming due for inspection. Rows with bad data are reported with a reason, so one bad entry doesn't stop the program or go unnoticed.

The sample data is made up, and the rules are simplified from the FAA's 100-hour and annual inspections. This is a practice project, not a maintenance tool.

## How it works

Each plane is checked against two separate limits:

| Limit | When it's due |
|---|---|
| Hours | 100 flight hours after the last inspection |
| Annual | The last day of the month, 12 months after the last annual |

- **Overdue:** past either limit
- **Due soon:** not overdue, but within 10 flight hours or 30 days of a limit

## Input

`fleet.csv` has a header row and four columns:

```
tail,totalHours,hoursAtLastInspection,lastAnnual
N101JB,412.6,330.1,2026-03-14
```

Dates use `YYYY-MM-DD`.

A row is rejected if:
- it doesn't have exactly four fields
- either hours value isn't a number
- the date isn't valid
- the hours at last inspection are greater than the total hours

## Running it

Requires Java 17 or newer. Run these from the project folder, since the program looks for `fleet.csv` there:

```
javac -d out Aircraft.java Report.java InspectionTracker.java
java -cp out InspectionTracker
```

Rejected rows print first, followed by the status of each valid plane:

```
Tail #: N103JB | Inspection Due: No | Inspection Due Soon: Yes
Tail #: N109JB | Inspection Due: Yes | Inspection Due Soon: No
```

## Tests

The tests use JUnit, which is included in `lib`:

```
javac -cp lib/junit-platform-console-standalone-6.1.3.jar -d out Aircraft.java Report.java InspectionTracker.java Tests.java
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute --class-path out --scan-class-path
```

## Project structure

- `InspectionTracker.java`: reads the file, validates each row, and prints the results
- `Aircraft.java`: stores one plane's data and works out its status
- `Report.java`: describes a rejected row
- `Tests.java`: unit tests

## Current Limitations

- Today's date is fixed at January 4, 2027 to keep results repeatable.
- An annual can also count as a 100-hour inspection. The program assumes `hoursAtLastInspection` already reflects that.
- Negative hours, blank tail numbers, and `NaN` are not rejected.

This project is not final and these issues will be addressed in future versions.