import java.util.Scanner;
import java.text.DecimalFormat;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat formatter = new DecimalFormat("#,###");

        System.out.println("========= NHAP THONG TIN HOA DON =====");

        System.out.print("Nhap ten khach hang: ");
        String tenKhach = scanner.nextLine();

        System.out.print("Nhap ten san pham: ");
        String tenSanPham = scanner.nextLine();

        System.out.print("Nhap gia san pham: ");
        double donGia = scanner.nextDouble();

        System.out.print("Nhap so luong mua: ");
        int soLuong = scanner.nextInt();

        System.out.print("Khach co the thanh vien? (true/false): ");
        boolean laThanhVien = scanner.nextBoolean();

        // 2. Tinh toan
        double thanhTien = donGia * soLuong;

        double giamGia = 0;
        if (laThanhVien) {
            giamGia = thanhTien * 0.10; // Giam 10%
        }

        double tienVAT = thanhTien * 0.08; // VAT 8% tren thanh tien

        // Theo cong thuc trong anh: Tong = Thanh tien - Giam gia + VAT
        double tongThanhToan = thanhTien - giamGia + tienVAT;

        // 3. Xuat ket qua
        System.out.println("=============== HOA DON ===============");
        System.out.println("Khach hang: " + tenKhach);
        System.out.println("San pham  : " + tenSanPham);
        System.out.println("So luong  : " + soLuong);
        System.out.println("Don gia   : " + formatter.format(donGia) + " VND");
        System.out.println("Thanh tien: " + formatter.format(thanhTien) + " VND");

        if (laThanhVien) {
            System.out.println("Giam gia thanh vien (10%): " + formatter.format(giamGia) + " VND");
        } else {
            System.out.println("Giam gia: 0 VND");
        }

        System.out.println("Tien VAT (8%): " + formatter.format(tienVAT) + " VND");
        System.out.println("Tong thanh toan: " + formatter.format(tongThanhToan) + " VND");
        System.out.println("=======================================");

        scanner.close();
    }
}