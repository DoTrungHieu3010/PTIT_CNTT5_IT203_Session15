package Ex02;
import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    private final Queue<Patient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("Đã thêm bệnh nhân: " + p);
        displayQueue();
    }

    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào");
            return null;
        }
        Patient p = queue.poll();
        System.out.println("Đang khám: " + p);
        displayQueue();
        return p;
    }

    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống");
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.println("Danh sách chờ: ");
        if (queue.isEmpty()) {
            System.out.println("(Không còn bệnh nhân)");
        } else {
            for (Patient p : queue) {
                System.out.println(p);
            }
        }
    }
}
