package ES10;

public class KeToan extends SinhVien {
    private float diemTinUngDung;

    public KeToan() {
    }

    public KeToan(int studentID, String name, String khoa, float diemTB, float diemTinUngDung) {
        super(studentID, name, khoa, diemTB);
        this.diemTinUngDung = diemTinUngDung;
    }

    public float getDiemTinUngDung() {
        return diemTinUngDung;
    }

    public void setDiemTinUngDung(float diemTinUngDung) {
        this.diemTinUngDung = diemTinUngDung;
    }

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.print("Nhap diem tin ung dung: ");
        setDiemTinUngDung(Float.parseFloat(sc.nextLine()));

    }

    @Override
    public void capNhatThongTin(int maSinhVien) {
        super.capNhatThongTin(maSinhVien);
        System.out.print("Nhap diem tin ung dung: ");
        setDiemTinUngDung(Float.parseFloat(sc.nextLine()));

    }

    @Override
    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Diem tin ung dung: " + getDiemTinUngDung());
    }

    @Override
    public String xetHocBong() {
        if (getDiemTB() >= 9 && getDiemTinUngDung() >= 9.5) {
            return "Dat";
        } else return "Khong dat";
    }
}
