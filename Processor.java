package ES10;


import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        DanhSachSinhVien danhSach = new DanhSachSinhVien();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("0. De thoat");
            System.out.println("1. De them");
            System.out.println("2. De xoa");
            System.out.println("3. De cap nhat");
            System.out.println("4. De tim");
            System.out.println("5. Xuat");
            System.out.println("6. De xem ai co hoc bong");
            System.out.print("Lua chon: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 0:
                    System.exit(1);
                case 1:
                    System.out.println("1. De them ke toan , 2. De them sinh vien luat");
                    int choice2 = Integer.parseInt(sc.nextLine());
                    if (choice2 == 1) {
                        KeToan kt = new KeToan();
                        danhSach.themDanhSach(kt);
                    } else if (choice2 == 2) {
                        Luat l = new Luat();
                        danhSach.themDanhSach(l);
                    }
                    break;
                case 2:
                    System.out.println("Nhap ma sinh vien nguoi muon xoa: ");
                    int maSinhVien = Integer.parseInt(sc.nextLine());
                    danhSach.xoaDanhSach(maSinhVien);
                    break;
                case 3:
                    System.out.println("Nhap ma sinh vien nguoi muon cap nhat: ");
                    int maSinhVien2 = Integer.parseInt(sc.nextLine());
                    danhSach.capNhatDanhSach(maSinhVien2);
                    break;
                case 4:
                    System.out.println("Nhap ma sinh vien nguoi muon tim: ");
                    int maSinhVien3 = Integer.parseInt(sc.nextLine());
                    danhSach.timKiem(maSinhVien3);
                    break;
                case 5:
                    danhSach.xuatDanhSach();
                    break;
                case 6:
                    danhSach.timSinhVienHocBong();
                    break;
                default:
                    System.out.println("Loi");
                    break;
            }
        }
    }
}
