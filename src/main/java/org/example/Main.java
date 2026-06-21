package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// File: Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("=== BÀI 1 & 2: PHÉP TOÁN SỐ HỌC ===");
        PhanSo ps1 = new PhanSo(1, 2); // 1/2
        PhanSo ps2 = new PhanSo(1, 3); // 1/3

        System.out.println("ps1 = " + ps1);
        System.out.println("ps2 = " + ps2);
        System.out.println("ps1 + ps2 = " + ps1.plus(ps2));       // Kết quả: 5/6
        System.out.println("ps1 - ps2 = " + ps1.minus(ps2));      // Kết quả: 1/6
        System.out.println("ps1 * ps2 = " + ps1.multiply(ps2));   // Kết quả: 1/6
        System.out.println("ps1 / ps2 = " + ps1.divide(ps2));     // Kết quả: 3/2

        // Kiểm thử nâng cao: Cộng phân số với số nguyên
        System.out.println("ps1 + 2 = " + ps1.plus(2));           // 1/2 + 2 = 5/2

        System.out.println("\n=== BÀI 3: PHÉP SO SÁNH ===");
        PhanSo ps3 = new PhanSo(2, 4); // Tự động rút gọn về 1/2
        PhanSo ps4 = new PhanSo(1, 3); // 1/3

        // Thử nghiệm equals thay thế cho == và !=
        System.out.println("ps1 == ps3: " + ps1.equals(ps3));     // True (1/2 == 2/4)
        System.out.println("ps1 != ps4: " + !ps1.equals(ps4));    // True (1/2 != 1/3)

        // Thử nghiệm compareTo thay thế cho < và >
        System.out.println("ps4 < ps1: " + (ps4.compareTo(ps1) < 0)); // True (1/3 < 1/2)
        System.out.println("ps1 > ps4: " + (ps1.compareTo(ps4) > 0)); // True (1/2 > 1/3)

        System.out.println("\n=== TEST LOGIC ===");
        try {
            PhanSo loi = new PhanSo(1, 0); // Mẫu số bằng 0
        } catch (ArgumentException ex) {
            System.out.println("Bat loi thanh cong: " + ex.getMessage());
        }
    }
}
