package ES10;

import java.util.Scanner;

public abstract class SinhVien {
    private int studentID;
    private String name;
    private String khoa;
    private float diemTB;
    Scanner sc = new Scanner(System.in);

    public SinhVien() {
    }

    public SinhVien(int studentID, String name, String khoa, float diemTB) {
        this.studentID = studentID;
        this.name = name;
        this.khoa = khoa;
        this.diemTB = diemTB;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }

    public void nhapThongTin() {
        System.out.println("Nhap ma sinh vien: ");
//        studentID = sc.nextInt();
        setStudentID(Integer.parseInt(sc.nextLine()));
        System.out.println("Nhap ten: ");
        setName(sc.nextLine());
        System.out.println("Nhap khoa: ");
        setKhoa(sc.nextLine());
        System.out.println("Nhap diem trung binh: ");
        setDiemTB(Float.parseFloat(sc.nextLine()));
    }

    public void capNhatThongTin(int maSinhVien) {
        System.out.print("Ma sinh vien: " + maSinhVien);
        setStudentID(maSinhVien);
        System.out.print("Nhap ten: ");
        setName(sc.nextLine());
        System.out.print("Nhap khoa: ");
        setKhoa(sc.nextLine());
        System.out.print("Nhap diem trung binh: ");
        setDiemTB(Float.parseFloat(sc.nextLine()));
    }

    public void xuatThongTin() {
        System.out.println("Ma sinh vien: " + getStudentID());
        System.out.println("Ten: " + getName());
        System.out.println("Khoa: " + getKhoa());
        System.out.println("Diem trung binh: " + getDiemTB());
    }

    public abstract String xetHocBong();


}
