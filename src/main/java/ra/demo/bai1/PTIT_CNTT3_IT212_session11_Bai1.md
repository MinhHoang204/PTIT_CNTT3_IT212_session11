## Đáp án lựa chọn: **Phương án B**
## 1. Lý do lựa chọn phương án B
Phương án B là lựa chọn tối ưu nhất vì tuân thủ đầy đủ cấu trúc của một Prompt chất lượng, giúp AI sinh
mã nguồn chính xác, giảm thiểu sai lệch ngữ cảnh và hạn chế hiện tượng hallucination.

### Phân tích theo cấu trúc 5 thành phần của Prompt
* **1. Role (Vai trò)
    * Prompt chỉ định rõ: **"Đóng vai Senior Java Developer"**.
    * Việc xác định vai trò giúp AI hiểu được tiêu chuẩn lập trình cần áp dụng:
        * Viết code theo best practice.
        * Đảm bảo tính dễ bảo trì.
        * Xử lý ngoại lệ đầy đủ.
        * Tuân thủ chuẩn của dự án doanh nghiệp.
* **2. Task (Nhiệm vụ)**
    * Nhiệm vụ được mô tả rõ ràng:
        * Viết class `PaymentValidator`.
        * Kiểm tra tính hợp lệ của thẻ tín dụng.
        * Áp dụng thuật toán Luhn.
    * Không có sự mơ hồ về mục tiêu cần thực hiện.
* **3. Context (Ngữ cảnh)**
    * Đưa ra bối cảnh:
        * Hệ thống E-commerce.
        * Validate trước khi gọi API thanh toán.
    * Giúp AI hiểu:
        * Đây là thành phần nghiệp vụ quan trọng.
        * Cần ưu tiên tính chính xác, độ tin cậy và xử lý lỗi.
* **4. Constraints (Ràng buộc)**
    * Quy định cụ thể:
        * Sử dụng Java 17.
        * Phải triển khai thuật toán Luhn.
        * Ném `IllegalArgumentException` khi:
            * Thẻ rỗng.
            * Thẻ chứa ký tự chữ.
    * Các ràng buộc này giúp:
        * Giảm khả năng AI tự suy diễn.
        * Tạo ra mã nguồn phù hợp với tiêu chuẩn dự án.
* **5. Output Format (Định dạng đầu ra)**
    * Chỉ trả về:
        * Mã nguồn Java.
        * Một code block duy nhất.
        * Không giải thích.
    * Giúp:
        * Dễ copy vào dự án.
        * Tránh sinh thêm nội dung không cần thiết.
        * Phù hợp với quy trình tích hợp mã nguồn.

## 2. Phân tích phương án A (Bị loại)
### Prompt
> "Viết cho tôi một class Java tên là PaymentValidator để kiểm tra số thẻ tín dụng bằng thuật toán Luhn. 
> Code ngắn gọn thôi nhé."
### Hạn chế
* **Không có Role**
    * AI không biết cần hành xử như một Senior Developer hay Junior Developer.
* **Thiếu Context**
    * Không đề cập đây là hệ thống thương mại điện tử.
    * Không biết class được dùng trước khi gọi API thanh toán.
* **Thiếu Constraints**
    * Không yêu cầu:
        * Java 17.
        * Xử lý ngoại lệ.
        * Validate dữ liệu đầu vào.
        * Quy tắc xử lý chuỗi rỗng.
* **Output không rõ ràng**
    * "Code ngắn gọn" có thể khiến AI:
        * Bỏ qua kiểm tra lỗi.
        * Viết code quá đơn giản.
        * Không tuân thủ coding standard.
### Rủi ro Hallucination
AI có thể tự suy diễn:
* Trả về kiểu `boolean` hoặc `String`.
* Không dùng thuật toán Luhn chuẩn.
* Không xử lý ngoại lệ.
* Sinh thêm `main()` hoặc code demo không cần thiết.

## 3. Phân tích phương án C (Bị loại)
### Prompt
> "Tôi cần một đoạn code kiểm tra thẻ tín dụng. Hãy viết bằng Java và sinh thêm cả database SQL để lưu
> thông tin thẻ. Nhớ hướng dẫn tôi cách cài đặt database và kết nối JDBC luôn nhé."
### Hạn chế
* **Sai lệch phạm vi bài toán (Scope Creep)**
    * Yêu cầu ban đầu:
        * Chỉ cần `PaymentValidator`.
    * Prompt lại yêu cầu thêm:
        * Database SQL.
        * JDBC.
        * Hướng dẫn cài đặt.
* **Không có Role**
    * AI không biết tiêu chuẩn phát triển phần mềm cần áp dụng.
* **Thiếu Context**
    * Không đề cập hệ thống E-commerce.
    * Không đề cập validate trước khi gọi API thanh toán.
* **Thiếu Constraints**
    * Không yêu cầu:
        * Thuật toán Luhn chuẩn.
        * Java 17.
        * Xử lý ngoại lệ.
### Rủi ro Hallucination
AI có thể:
* Tự tạo cấu trúc bảng lưu số thẻ tín dụng không an toàn.
* Đề xuất lưu số thẻ dạng plain text, vi phạm tiêu chuẩn bảo mật.
* Sinh thêm nhiều thành phần không liên quan.
* Làm người dùng mất tập trung vào yêu cầu chính.
### Rủi ro nghiệp vụ
Trong thực tế, lưu trực tiếp thông tin thẻ tín dụng có thể vi phạm các tiêu chuẩn bảo mật như:
* PCI DSS
* Chính sách bảo vệ dữ liệu thanh toán của doanh nghiệp.