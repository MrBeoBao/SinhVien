package ES10;

public class Luat extends SinhVien {
    private int diemToeic;

    public Luat() {
    }

    public Luat(int studentID, String name, String khoa, float diemTB, int diemToeic) {
        super(studentID, name, khoa, diemTB);
        this.diemToeic = diemToeic;
    }

    public int getDiemToeic() {
        return diemToeic;
    }

    public void setDiemToeic(int diemToeic) {
        this.diemToeic = diemToeic;
    }

    @Override
    public String xetHocBong() {
        if (getDiemTB() >= 9 && getDiemToeic() >= 700) {
            return "Dat";
        } else return "Khong dat";
    }

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.print("Nhap diem toeic: ");
        setDiemToeic(Integer.parseInt(sc.nextLine()));
    }

    @Override
    public void capNhatThongTin(int maSinhVien) {
        super.capNhatThongTin(maSinhVien);
        System.out.print("Nhap diem toeic: ");
        setDiemToeic(Integer.parseInt(sc.nextLine()));
    }

    public void xuatThongTin() {
        super.xuatThongTin();
        System.out.println("Diem toeic: " + getDiemToeic());
    }

}
