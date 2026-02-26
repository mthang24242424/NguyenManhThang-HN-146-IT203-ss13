import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bai2 {
    public static void main(String[] args) {
        List<String> danhSachThuoc = new ArrayList<>();
        danhSachThuoc.add("Paracetamol");
        danhSachThuoc.add("Ibuprofen");
        danhSachThuoc.add("Panadol");
        danhSachThuoc.add("Paracetamol");
        danhSachThuoc.add("Aspirin");
        danhSachThuoc.add("Ibuprofen");

        List<String> thuocKhongTrung = new ArrayList<>();

        for (String thuoc : danhSachThuoc) {
            if (!thuocKhongTrung.contains(thuoc)) {
                thuocKhongTrung.add(thuoc);
            }
        }

        Collections.sort(thuocKhongTrung);

        System.out.println(thuocKhongTrung);
    }
}