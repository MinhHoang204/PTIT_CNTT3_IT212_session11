## 1. Mega-Prompt
```text
Vai trò:
Bạn là Senior QA Engineer và Senior Java Developer, có kinh nghiệm thiết kế Test Case, Mock Data và Unit Test cho hệ thống xác thực người dùng.

Mục tiêu:
Tự động sinh dữ liệu giả lập và mã nguồn Unit Test cho phương thức:

login(String username, String password)

Ngữ cảnh:
Hệ thống hiện chưa có Database test. Cần tạo Mock Data trực tiếp để kiểm thử trước khi merge code lên nhánh chính.

Yêu cầu nghiệp vụ:
Hãy giả định phương thức login() hoạt động theo quy tắc sau:
- Trả về true nếu username và password hợp lệ.
- Trả về false nếu sai mật khẩu.
- Trả về false nếu tài khoản bị khóa.
- Trả về false nếu phát hiện chuỗi có dấu hiệu SQL Injection.
- Trả về false nếu username hoặc password rỗng.

Nhiệm vụ:
1. Sinh bộ Mock Data JSON gồm đúng 5 user đại diện cho các kịch bản:
   - Đăng nhập thành công.
   - Sai mật khẩu.
   - Tài khoản bị khóa.
   - Dữ liệu chứa SQL Injection.
   - Mật khẩu rỗng.

2. Mỗi user phải có các thuộc tính:
   - username
   - password
   - accountLocked
   - expectedResult
   - description

3. Sinh mã nguồn JUnit 5 bằng Java:
   - Đọc dữ liệu từ JSON.
   - Sử dụng Parameterized Test.
   - Tự tạo lớp UserAuthentication giả lập nếu cần.
   - Viết đầy đủ assertion cho từng kịch bản.
   - Không sử dụng Database thật.
   - Không sử dụng framework bên ngoài ngoài JUnit 5 và Jackson.

Định dạng đầu ra:
1. Trả về một code block JSON chứa Mock Data.
2. Trả về một code block Java chứa toàn bộ mã nguồn Unit Test.
3. Không giải thích thêm ngoài hai code block trên.
```

## 2. Bộ Mock Data (JSON)
```json
[
  {
    "username": "john",
    "password": "Password123",
    "accountLocked": false,
    "expectedResult": true,
    "description": "Thông tin đăng nhập hợp lệ"
  },
  {
    "username": "john",
    "password": "WrongPassword",
    "accountLocked": false,
    "expectedResult": false,
    "description": "Sai mật khẩu"
  },
  {
    "username": "lockedUser",
    "password": "Password123",
    "accountLocked": true,
    "expectedResult": false,
    "description": "Tài khoản bị khóa"
  },
  {
    "username": "admin' OR '1'='1",
    "password": "123456",
    "accountLocked": false,
    "expectedResult": false,
    "description": "Chuỗi có dấu hiệu SQL Injection"
  },
  {
    "username": "emptyPasswordUser",
    "password": "",
    "accountLocked": false,
    "expectedResult": false,
    "description": "Mật khẩu rỗng"
  }
]
```