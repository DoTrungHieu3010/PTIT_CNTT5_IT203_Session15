package Ex04;
import java.util.*;

public class EmergencyQueue {
    Queue<EmergencyPatient> urgent = new LinkedList<>();
    Queue<EmergencyPatient> normal = new LinkedList<>();

    public void addPatient(EmergencyPatient p) {
        if (p.priority == 1) urgent.offer(p);
        else normal.offer(p);
    }

    public EmergencyPatient callNextPatient() {
        if (!urgent.isEmpty()) return urgent.poll();
        if (!normal.isEmpty()) return normal.poll();
        return null;
    }

    public void displayQueue() {
        System.out.println("Cấp cứu: " + urgent);
        System.out.println("Thường : " + normal);
    }
}