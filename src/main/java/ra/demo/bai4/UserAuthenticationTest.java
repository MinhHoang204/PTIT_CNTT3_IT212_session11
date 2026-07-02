package ra.demo.bai4;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserAuthenticationTest {
    static class UserData {
        public String username;
        public String password;
        public boolean accountLocked;
        public boolean expectedResult;
        public String description;
    }

    /**
     * Giả lập lớp xác thực người dùng.
     */
    static class UserAuthentication {
        public boolean login(String username, String password) {
            if (username == null || username.isBlank()
                    || password == null || password.isBlank()) {
                return false;
            }

            String lowerUsername = username.toLowerCase();

            if (lowerUsername.contains("'")
                    || lowerUsername.contains("--")
                    || lowerUsername.contains(" or ")) {
                return false;
            }

            if ("lockedUser".equals(username)) {
                return false;
            }

            return "john".equals(username)
                    && "Password123".equals(password);
        }
    }

    static Stream<UserData> loginData() throws Exception {
        String json = """
            [
              {
                "username":"john",
                "password":"Password123",
                "accountLocked":false,
                "expectedResult":true,
                "description":"Thông tin đăng nhập hợp lệ"
              },
              {
                "username":"john",
                "password":"WrongPassword",
                "accountLocked":false,
                "expectedResult":false,
                "description":"Sai mật khẩu"
              },
              {
                "username":"lockedUser",
                "password":"Password123",
                "accountLocked":true,
                "expectedResult":false,
                "description":"Tài khoản bị khóa"
              },
              {
                "username":"admin' OR '1'='1",
                "password":"123456",
                "accountLocked":false,
                "expectedResult":false,
                "description":"Chuỗi có dấu hiệu SQL Injection"
              },
              {
                "username":"emptyPasswordUser",
                "password":"",
                "accountLocked":false,
                "expectedResult":false,
                "description":"Mật khẩu rỗng"
              }
            ]
            """;

        ObjectMapper mapper = new ObjectMapper();
        List<UserData> users =
                mapper.readValue(json, new TypeReference<List<UserData>>() {});

        return users.stream();
    }

    @ParameterizedTest(name = "{index} - {0.description}")
    @MethodSource("loginData")
    void login_shouldReturnExpectedResult(UserData data) {
        UserAuthentication authentication =
                new UserAuthentication();

        boolean actual =
                authentication.login(
                        data.username,
                        data.password
                );

        assertEquals(
                data.expectedResult,
                actual,
                data.description
        );
    }
}