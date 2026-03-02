package Ex02;

public class Main {
    public static void main(String[] args) {
        PatientQueue patient = new PatientQueue();

        patient.addPatient(new Patient("P01", "An", 25));
        patient.addPatient(new Patient("P02", "Bình", 40));
        patient.addPatient(new Patient("P03", "Chi", 30));

        System.out.println("Bệnh nhân tiếp theo: " + patient.peekNextPatient());
        System.out.println();

        patient.callNextPatient();
        patient.callNextPatient();

        System.out.println("Bệnh nhân tiếp theo: " + patient.peekNextPatient());
    }
}
