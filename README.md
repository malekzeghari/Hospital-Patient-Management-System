# Hospital Patient Management System

A Java console-based academic project demonstrating object-oriented programming through a simplified hospital model. Developed by Malek Zeghari for a university Java programming course.

## Features
- Abstract patient model with emergency and long-term patient subclasses.
- Patient billing based on hospital services, emergency fees, and daily admission rates.
- Doctor salary and overtime calculations based on academic degree.
- Department and hospital service models.
- Sorting patients by bill amount and doctors by salary using the Comparable interface.
- Reporting individual patient bills and aggregate billing totals.

## Object-oriented concepts
Encapsulation, inheritance, abstraction, polymorphism, interfaces, and Java collections.

## Source files
| File | Responsibility |
|---|---|
| `Main.java` | Demonstration with predefined example records and reports |
| `PatientBase.java` | Abstract patient model |
| `EmergencyPatient.java` | Emergency patient billing |
| `LongTermPatient.java` | Long-term patient billing |
| `Billable.java` | Billing interface and demonstration tax constant |
| `Doctor.java` | Doctor model and salary calculation |
| `Department.java` | Department model and collection methods |
| `HospitalService.java` | Hospital services associated with patients |

## Running the demo
With a Java Development Kit installed, run the following from the project directory:

```bash
javac *.java
java Main
```

Alternatively, import the Java source files into an Eclipse Java project and run Main.

## Limitations
This is an object-oriented programming exercise using predefined demonstration records, not a real hospital system. It does not include a database, graphical interface, or production billing rules. The original demonstration tax constant is 1; the emergency billing calculation and degree spelling should be reviewed against the assignment specification before extending the project.
