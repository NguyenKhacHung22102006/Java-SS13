import java.util.*;

class Patient {
    String id;
    String fullName;
    int age;
    String diagnosis;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return "ID : " + id +
                " | FullName : " + fullName +
                " | Age : " + age +
                " | Diagnosis : " + diagnosis + " |";
    }
}

public class bai05 {

    static Scanner sc = new Scanner(System.in);
    static List<Patient> list = new ArrayList<>();
    public static void addPatient() {
        System.out.print("Nhập ID bệnh nhân: ");
        String id = sc.nextLine();
        for (Patient p : list) {
            if (p.id.equals(id)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên bệnh nhân: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        list.add(new Patient(id, name, age, diagnosis));
        System.out.println("Bệnh nhân đã được thêm thành công.");
    }
    public static void updateDiagnosis() {
        System.out.print("Nhập ID bệnh nhân để cập nhật: ");
        String id = sc.nextLine();

        for (Patient p : list) {
            if (p.id.equals(id)) {
                System.out.print("Nhập chẩn đoán mới: ");
                p.diagnosis = sc.nextLine();
                System.out.println("Chẩn đoán đã được cập nhật.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }
    public static void removePatient() {
        System.out.print("Nhập ID bệnh nhân để xuất viện: ");
        String id = sc.nextLine();

        Iterator<Patient> it = list.iterator();
        while (it.hasNext()) {
            Patient p = it.next();
            if (p.id.equals(id)) {
                it.remove();
                System.out.println("Đã xuất viện bệnh nhân.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân với ID đã cho.");
    }
    public static void sortPatients() {
        Collections.sort(list, (a, b) -> {
            if (b.age != a.age) {
                return b.age - a.age;
            }
            return a.fullName.compareTo(b.fullName);
        });

        System.out.println("Danh sách bệnh nhân đã được sắp xếp.");
    }
    public static void displayPatients() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        System.out.println("=====Danh sách bệnh nhân=====");
        for (Patient p : list) {
            System.out.println(p);
        }
    }
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=========MENU=========");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách bệnh nhân");
            System.out.println("5. Hiển thị danh sách bệnh nhân");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    removePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    displayPatients();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }

        } while (choice != 6);
    }
}