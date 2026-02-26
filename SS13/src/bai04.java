import java.util.LinkedList;

public class bai04 {

    private LinkedList<String> queue = new LinkedList<>();
    public void patientCheckIn(String name) {
        queue.addLast(name);
    }
    public void emergencyCheckIn(String name) {
        queue.addFirst("*" + name); // đánh dấu cấp cứu
    }
    public void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân");
            return;
        }

        String name = queue.removeFirst();

        if (name.startsWith("*")) {
            System.out.println("Đang cấp cứu: " + name.substring(1));
        } else {
            System.out.println("Đang khám: " + name);
        }
    }
    public static void main(String[] args) {

        bai04 er = new bai04();
        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}