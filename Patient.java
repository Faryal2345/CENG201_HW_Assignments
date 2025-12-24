public class Patient {
    int id; // Unique identifier [cite: 27]
    String name; // Patient's full name [cite: 28]
    int severity; // Severity level of illness (1-10) [cite: 29]
    int age; // Patient's age [cite: 30]

    // Constructor to initialize the patient [cite: 175]
    public Patient(int id, String name, int severity, int age) {
        this.id = id; // [cite: 176]
        this.name = name; // [cite: 177]
        this.severity = severity; // [cite: 178]
        this.age = age; // [cite: 179]
    }

    // toString method used for printList() Task [cite: 35]
    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Severity: " + severity + " | Age: " + age;
    }
}