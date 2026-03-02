package Ex04;

public class Main {
    public static void main(String[] args) {
        EmergencyQueue q = new EmergencyQueue();

        q.addPatient(new EmergencyPatient("P1","A",2));
        q.addPatient(new EmergencyPatient("P2","B",1));
        q.addPatient(new EmergencyPatient("P3","C",2));

        q.displayQueue();

        System.out.println("Khám: " + q.callNextPatient());
        System.out.println("Khám: " + q.callNextPatient());
    }
}
