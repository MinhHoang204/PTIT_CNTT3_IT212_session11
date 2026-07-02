package ra.demo.bai2;

public class DiscountCalculator {
    public double cD(double a, int b, boolean c) {

        // Giá trị mặc định là tổng tiền ban đầu
        double d = a;

        // Khách hàng Gold được giảm 15%
        if (b == 2) {
            d = a * 0.85;
        }
        // Khách hàng Silver được giảm 5%
        else if (b == 1) {
            d = a * 0.95;
        }

        // Nếu sử dụng voucher freeship thì trừ thêm phí vận chuyển cố định
        if (c) {
            d -= 5;
        }

        return d;
    }
}