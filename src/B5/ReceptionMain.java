package B5;

import java.util.Scanner;

public class ReceptionMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdmissionController controller = new AdmissionController();
        while (true) {
            System.out.println("\n---MENU---");
            System.out.println("1. Xem giuong trong");
            System.out.println("2. Tiep nhan benh nhan moi");
            System.out.println("3. Thoat");
            System.out.print("Moi chon (1-3): ");
            try {
                int menu = Integer.parseInt(sc.nextLine());
                if (menu == 3) break;
                switch (menu) {
                    case 1:
                        controller.showEmptyBeds();
                        break;
                    case 2:
                        System.out.print("Nhap ten BN: "); String ten = sc.nextLine();
                        System.out.print("Nhap tuoi: "); int tuoi = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhap ma giuong: "); int maGiuong = Integer.parseInt(sc.nextLine());
                        System.out.print("So tien tam ung: "); double tien = Double.parseDouble(sc.nextLine());
                        controller.tiepNhanBenhNhan(ten, tuoi, maGiuong, tien);
                        break;
                    default:
                        System.out.println("Lua chon khong hop le");
                }
            } catch (Exception e) {
                System.out.println("Loi: Nhap sai dinh dang hay thu lai");
            }
        }
        System.out.println("Tam biet");
    }
}
