import java.time.Year;
import java.util.Arrays;

public class Student {
    private String ho;
    private String tenLot;
    private String ten;
    private BirthDate ngaySinh;
    private double[] danhSachDiem;

    public Student(String ho, String tenLot, String ten, BirthDate ngaySinh, double[] danhSachDiem) {
        this.ho = ho;
        this.tenLot = tenLot;
        this.ten = ten;
        this.ngaySinh = ngaySinh;
        this.danhSachDiem = danhSachDiem;
    }

    // Lấy full name
    public String getFullName() {
        return ho + " " + tenLot + " " + ten;
    }

    // Tính TBC điểm
    public double tinhDiemTrungBinh() {
        double tong = 0;
        for (double d : danhSachDiem) {
            tong += d;
        }
        return tong / danhSachDiem.length;
    }

    // In ngày sinh
    public String getNgaySinh() {
        return ngaySinh.toString();
    }

    // Tính tuổi
    public int tinhTuoi() {
        int namHienTai = Year.now().getValue();
        return namHienTai - ngaySinh.getYear();
    }

    // Tạo JSON cho object
    public String toJson() {
        return "{"
                + "\"fullName\":\"" + getFullName() + "\","
                + "\"ngaySinh\":\"" + getNgaySinh() + "\","
                + "\"tuoi\":" + tinhTuoi() + ","
                + "\"diemTrungBinh\":" + tinhDiemTrungBinh() + ","
                + "\"danhSachDiem\":" + Arrays.toString(danhSachDiem)
                + "}";
    }
}
