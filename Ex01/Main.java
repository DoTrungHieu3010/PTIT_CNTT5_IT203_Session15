package Ex01;

public class Main {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();
        history.addEdit(new EditAction("Thêm chẩn đoán viêm họng", "09:00"));
        history.addEdit(new EditAction("Cập nhật nhiệt độ 38.5°C", "09:05"));
        history.addEdit(new EditAction("Thêm thuốc Paracetamol", "09:10"));
        System.out.println("Chỉnh sửa gần nhất: " + history.getLatestEdit());
        history.undoEdit();
        history.undoEdit();
        System.out.println("Chỉnh sửa gần nhất hiện tại: " + history.getLatestEdit());
    }
}
