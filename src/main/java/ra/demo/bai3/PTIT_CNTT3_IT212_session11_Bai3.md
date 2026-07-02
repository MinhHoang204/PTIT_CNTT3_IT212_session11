## 1. Vì sao cách tiếp cận "giao phó hoàn toàn cho AI tìm lỗi" thất bại?
### Prompt cũ
> "Tìm lỗi và sửa code giúp tôi."

### Nguyên nhân thất bại
* **Thiếu Business Context**
    * AI chỉ nhìn thấy cú pháp và cấu trúc code, không biết quy tắc nghiệp vụ:
      > "Đơn hàng từ 500.000 VNĐ trở lên (>=) mới được miễn phí vận chuyển."

* **Lỗi thuộc về nghiệp vụ (Business Logic) chứ không phải cú pháp**
    * Đoạn code:
```java
if (order.getTotalAmount() > 500000)
```
không gây lỗi biên dịch và hoàn toàn hợp lệ về mặt cú pháp.
* **AI có xu hướng tối ưu cú pháp trước**
    * Khi không có ngữ cảnh nghiệp vụ, AI thường:
        * Chuyển `if-else` sang toán tử ba ngôi.
        * Rút gọn code.
        * Đổi tên biến.
        * Bỏ qua lỗi toán tử `>` và `>=`.
* **Không có tiêu chí để đối chiếu**
    * AI không biết giá trị `500000` có được tính là đủ điều kiện freeship hay không.
    * Vì vậy AI không thể xác định đây là bug.

### Kết luận
Đối với các lỗi nghiệp vụ ẩn (Hidden Business Logic Bug), AI chỉ có thể phát hiện chính xác khi được cung cấp:

* Business Rule.
* Ngữ cảnh hệ thống.
* Kỳ vọng đầu ra của chương trình.

# 2. Prompt nâng cao
```text id="9e3u4r"
Vai trò:
Bạn là Senior Java Developer và Software Maintenance Engineer.

Mục tiêu:
Phân tích đoạn mã Java, đối chiếu với luật nghiệp vụ để tìm lỗi logic ẩn và thực hiện refactor theo chuẩn Clean Code.

Ngữ cảnh:
Hệ thống TechShop có tính năng kiểm tra điều kiện miễn phí vận chuyển.

Business Rule:
- Đơn hàng có tổng tiền từ 500.000 VNĐ trở lên (>= 500000)
  thì được miễn phí vận chuyển.
- Đơn hàng dưới 500.000 VNĐ thì không được miễn phí vận chuyển.

Yêu cầu:
1. Đối chiếu mã nguồn với Business Rule.
2. Chỉ ra nếu có lỗi logic hoặc sai toán tử điều kiện.
3. Giải thích tác động của lỗi đối với người dùng.
4. Refactor lại hàm theo chuẩn Clean Code.
5. Loại bỏ các khối if-else thừa nếu có.
6. Giữ nguyên hành vi nghiệp vụ đúng sau khi sửa.

Định dạng đầu ra:
1. Mô tả lỗi.
2. Giải thích nguyên nhân.
3. Đưa ra phiên bản mã nguồn đã refactor trong Java code block.

Đoạn code cần phân tích:

public boolean isFreeShip(Order order) {
    if (order.getTotalAmount() > 500000) {
        return true;
    } else {
        return false;
    }
}
```

# 3. Kết quả Refactor của AI
## Lỗi phát hiện
* Business Rule yêu cầu:
```text
>= 500000
```
* Nhưng mã nguồn đang sử dụng:
```text
> 500000
```

### Hậu quả
* Đơn hàng có giá trị đúng bằng **500.000 VNĐ** sẽ:
    * Không được miễn phí vận chuyển.
    * Khách hàng bị tính phí sai.
    * Dễ phát sinh khiếu nại và mất niềm tin vào hệ thống.

## Mã nguồn sau khi Refactor
```java id="l0u8a2"
public boolean isFreeShip(Order order) {
    return order.getTotalAmount() >= 500_000;
}
```

## Lợi ích của phiên bản Refactor
* Sửa đúng lỗi nghiệp vụ (`>=`).
* Loại bỏ `if-else` dư thừa.
* Mã nguồn ngắn gọn, dễ đọc.
* Tuân thủ nguyên tắc Clean Code.
* Giảm nguy cơ phát sinh regression bug trong tương lai.