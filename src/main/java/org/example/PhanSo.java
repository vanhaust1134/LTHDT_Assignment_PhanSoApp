package org.example;

// File: PhanSo.java
import java.util.Objects;

public class PhanSo implements Comparable<PhanSo> {
    private int tuSo;
    private int mauSo;

    // Constructor tự động rút gọn
    public PhanSo(int tuSo, int mauSo) {
        if (mauSo == 0) {
            throw new ArgumentException("Mau so khong duoc bang 0!");
        }
        // Xử lý dấu: đưa dấu âm lên tử số
        if (mauSo < 0) {
            tuSo = -tuSo;
            mauSo = -mauSo;
        }
        int ucln = UCLN(Math.abs(tuSo), mauSo);
        this.tuSo = tuSo / ucln;
        this.mauSo = mauSo / ucln;
    }

    // Constructor tạo nhanh phân số từ số nguyên
    public PhanSo(int soNguyen) {
        this(soNguyen, 1);
    }

    // Getters
    public int getTuSo() { return tuSo; }
    public int getMauSo() { return mauSo; }

    // Tính ước chung lớn nhất
    private static int UCLN(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    // Phương thức rút gọn
    public PhanSo rutGon() {
        return new PhanSo(this.tuSo, this.mauSo);
    }

    // === BÀI TẬP 2: CÁC PHÉP TOÁN SỐ HỌC ===

    // Phép cộng hai phân số: a/b + c/d = (ad + cb)/(bd)
    public PhanSo plus(PhanSo other) {
        int tu = this.tuSo * other.mauSo + other.tuSo * this.mauSo;
        int mau = this.mauSo * other.mauSo;
        return new PhanSo(tu, mau);
    }

    // YÊU CẦU NÂNG CAO: Cộng phân số với số nguyên
    public PhanSo plus(int soNguyen) {
        return this.plus(new PhanSo(soNguyen));
    }

    // Phép trừ hai phân số
    public PhanSo minus(PhanSo other) {
        int tu = this.tuSo * other.mauSo - other.tuSo * this.mauSo;
        int mau = this.mauSo * other.mauSo;
        return new PhanSo(tu, mau);
    }

    // Phép nhân hai phân số
    public PhanSo multiply(PhanSo other) {
        return new PhanSo(this.tuSo * other.tuSo, this.mauSo * other.mauSo);
    }

    // Phép chia hai phân số (Xử lý chia cho phân số 0)
    public PhanSo divide(PhanSo other) {
        if (other.tuSo == 0) {
            throw new ArithmeticException("Khong the chia cho phan so co gia tri bang 0!");
        }
        return new PhanSo(this.tuSo * other.mauSo, this.mauSo * other.tuSo);
    }

    // === BÀI TẬP 3: CÁC PHÉP SO SÁNH ===

    // So sánh bằng nhau thay thế cho operator ==
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PhanSo phanSo = (PhanSo) obj;
        // Do đã rút gọn trong constructor nên chỉ cần so sánh tử và mẫu
        return tuSo == phanSo.tuSo && mauSo == phanSo.mauSo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tuSo, mauSo);
    }

    // So sánh lớn hơn / nhỏ hơn thay thế cho operator < và >
    @Override
    public int compareTo(PhanSo other) {
        // Quy đồng mẫu số để so sánh tử số: (a*d) so với (c*b)
        int hieu = this.tuSo * other.mauSo - other.tuSo * this.mauSo;
        return Integer.compare(hieu, 0);
    }

    // Override ToString hiển thị định dạng chuẩn
    @Override
    public String toString() {
        if (mauSo == 1) return String.valueOf(tuSo);
        return tuSo + "/" + mauSo;
    }
}

// Class Exception tên lỗi
class ArgumentException extends RuntimeException {
    public ArgumentException(String message) {
        super(message);
    }
}

