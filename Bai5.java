import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Patient {
    private String id;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return id + " | " + fullName + " | " + age + " | " + diagnosis;
    }
}

public class Bai5 {

    static ArrayList<Patient> patients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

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
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }
        } while (choice != 5);
    }

    static void addPatient() {
        System.out.print("ID: ");
        String id = sc.nextLine();

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Họ tên: ");
        String name = sc.nextLine();
        System.out.print("Tuổi: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Chẩn đoán: ");
        String diagnosis = sc.nextLine();

        patients.add(new Patient(id, name, age, diagnosis));
        System.out.println("Đã thêm bệnh nhân.");
    }

    static void updateDiagnosis() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.print("Chẩn đoán mới: ");
                p.setDiagnosis(sc.nextLine());
                System.out.println("Cập nhật thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân.");
    }

    static void removePatient() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                patients.remove(p);
                System.out.println("Đã xuất viện.");
                return;
            }
        }
        System.out.println("Không tìm thấy bệnh nhân.");
    }

    static void sortPatients() {
        patients.sort(new Comparator<Patient>() {
            @Override
            public int compare(Patient o1, Patient o2) {
                if (o1.getAge() != o2.getAge()) {
                    return o2.getAge() - o1.getAge();
                }
                return o1.getFullName().compareTo(o2.getFullName());
            }
        });

        System.out.println("Danh sách sau khi sắp xếp:");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
}