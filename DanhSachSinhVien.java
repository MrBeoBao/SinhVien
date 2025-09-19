package ES10;

import java.util.ArrayList;

public class DanhSachSinhVien {
    ArrayList<SinhVien> danhSachSinhVien = new ArrayList<>();

    public void themDanhSach(SinhVien sv) {
        sv.nhapThongTin();
        danhSachSinhVien.add(sv);
    }

    public void capNhatDanhSach(int maSinhVien) {
        for (int i = 0; i < danhSachSinhVien.size(); i++) {
            if (danhSachSinhVien.get(i).getStudentID() == maSinhVien) {
                danhSachSinhVien.get(i).capNhatThongTin(maSinhVien);
                break;
            }
        }
    }

    public void xoaDanhSach(int maSinhVien) {
        for (int i = 0; i < danhSachSinhVien.size(); i++) {
            if (danhSachSinhVien.get(i).getStudentID() == maSinhVien) {
                danhSachSinhVien.remove(i);
                break;
            }
        }
    }

    public void timKiem(int maSinhVien) {
        for (int i = 0; i < danhSachSinhVien.size(); i++) {
            if (danhSachSinhVien.get(i).getStudentID() == maSinhVien) {
                danhSachSinhVien.get(i).xuatThongTin();
                break;
            }
        }
    }

    public void xuatDanhSach() {
        for (int i = 0; i < danhSachSinhVien.size(); i++) {
            danhSachSinhVien.get(i).xuatThongTin();
        }
    }

    public void timSinhVienHocBong(){
        for(int i = 0; i < danhSachSinhVien.size(); i++){
            if(danhSachSinhVien.get(i).xetHocBong().equals("Dat")){
                danhSachSinhVien.get(i).xuatThongTin();
            }
        }
    }

}




