package Ex04;

public class EmergencyPatient {
    String id;
    String name;
    int priority;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String toString() {
        return id + "-" + name + "(P" + priority + ")";
    }
}