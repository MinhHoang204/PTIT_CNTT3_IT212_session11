## 1. Phân tích lỗ hổng của Prompt thô sơ
### Prompt cũ
> "Giải thích hàm này làm gì và thêm comment vào code giúp tôi: [Đoạn code]"
### Lỗ hổng
* **Không xác định vai trò (Role)**
    * AI không biết cần hành xử như một Senior Developer, Business Analyst hay Technical Writer.
    * Dễ tạo ra phần giải thích ở mức quá chung chung.
* **Thiếu mục tiêu cụ thể (Task)**
    * Không yêu cầu:
        * Phân tích nghiệp vụ.
        * Đặt lại ý nghĩa biến.
        * Sinh Javadoc chuẩn.
        * Viết comment inline.
* **Thiếu ngữ cảnh (Context)**
    * AI không biết đây là hệ thống thương mại điện tử.
    * Không biết ý nghĩa nghiệp vụ của các biến.
* **Thiếu ràng buộc (Constraints)**
    * Không yêu cầu:
        * Giữ nguyên logic.
        * Mapping biến nghiệp vụ.
        * Sử dụng thuật ngữ của dự án.
        * Chỉ comment các đoạn phức tạp.
* **Thiếu định dạng đầu ra (Output Format)**
    * AI có thể:
        * Chỉ giải thích bằng văn bản.
        * Không sinh code.
        * Sinh comment không theo chuẩn Javadoc.
### Rủi ro Hallucination
* AI có thể đoán sai:
    * `b` là số lượng sản phẩm.
    * `c` là coupon giảm giá.
    * `a` là giá sau thuế.
* Comment sinh ra không phản ánh đúng nghiệp vụ của hệ thống.

## 2. Prompt tối ưu
```text
Vai trò:
Bạn là Senior Java Developer và Software Maintenance Engineer có kinh nghiệm bảo trì hệ thống E-commerce.

Mục tiêu:
Phân tích đoạn mã Java cũ, dịch ngược logic nghiệp vụ, giải thích ý nghĩa các biến và sinh tài liệu phục vụ bảo trì.

Ngữ cảnh:
Đây là hàm tính toán chiết khấu của hệ thống bán hàng. Các quy ước nghiệp vụ như sau:
- b = 1 → Khách hàng Silver.
- b = 2 → Khách hàng Gold.
- c → Voucher miễn phí vận chuyển (freeship).

Ràng buộc:
1. Không được thay đổi logic xử lý.
2. Giữ nguyên tên phương thức.
3. Sinh Javadoc chuẩn cho phương thức.
4. Thêm comment inline cho các dòng có điều kiện hoặc công thức phức tạp.
5. Giải thích ý nghĩa của từng biến trong comment.
6. Sử dụng thuật ngữ nghiệp vụ của hệ thống E-commerce.
7. Nếu có phần logic chưa chắc chắn, ghi chú bằng TODO thay vì tự suy diễn.

Định dạng đầu ra:
1. Giải thích ngắn gọn chức năng của hàm.
2. Bảng mapping các biến.
3. Trả về toàn bộ mã nguồn Java đã được bổ sung Javadoc và comment.
4. Chỉ sử dụng Markdown và Java code block.

Đoạn code cần phân tích:

public double cD(double a, int b, boolean c) {
    double d = a;
    if (b == 2) {
        d = a * 0.85;
    } else if (b == 1) {
        d = a * 0.95;
    }
    if (c) {
        d -= 5;
    }
    return d;
}
```

## 3. Kết quả đầu ra của AI
### Giải thích chức năng
Hàm `cD()` dùng để tính số tiền cuối cùng mà khách hàng phải thanh toán sau khi áp dụng:
* Chính sách chiết khấu theo hạng thành viên.
* Voucher miễn phí vận chuyển.

### Mapping các biến
| Biến | Ý nghĩa                                          |
| ---- | ------------------------------------------------ |
| a    | Tổng giá trị đơn hàng ban đầu                    |
| b    | Hạng khách hàng (1 = Silver, 2 = Gold)           |
| c    | Có sử dụng voucher miễn phí vận chuyển hay không |
| d    | Giá trị đơn hàng sau khi áp dụng ưu đãi          |