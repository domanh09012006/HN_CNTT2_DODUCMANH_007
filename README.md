# BÀI TẬP LỚN

# PHẦN 1

### Mã nguồn ban đầu

```java
public class OrderFulfillmentService {
    public FulfillmentResult processOrder(Order order, User customer) {
        if (order.getPaymentStatus() != PaymentStatus.PAID) {
            throw new RuntimeException("Order is not paid yet");
        }

        for (OrderItem item : order.getItems()) {
            String type = item.getProductType();

            if (type.equals("DIGITAL_COURSE")) {
                System.out.println("Granting access to course ID: " + item.getProductId());
                System.out.println("Sending email with login credentials to " + customer.getEmail());
            } else if (type.equals("PHYSICAL_STANDARD")) {
                System.out.println("Generating shipping label for standard delivery...");
                System.out.println("Deducting inventory in warehouse for item: " + item.getProductId());
            } else if (type.equals("PHYSICAL_FRAGILE")) {
                System.out.println("Applying special bubble wrap packaging...");
                System.out.println("Booking specialized fragile courier for item: " + item.getProductId());
                System.out.println("Adding extra shipping insurance...");
            } else {
                throw new RuntimeException("Product type not supported for fulfillment");
            }
        }

        order.setStatus("FULFILLED");
        return new FulfillmentResult(order.getId(), "SUCCESS");
    }
}
```



# Prompt 

```text
Bạn hãy đóng vai trò là một Senior Java Software Architect có nhiều kinh nghiệm thiết kế hệ thống Enterprise.

Bối cảnh:
Tôi đang bảo trì một hệ thống thương mại điện tử (E-commerce). Đoạn mã dưới đây xử lý nghiệp vụ hoàn tất đơn hàng nhưng đang vi phạm nguyên tắc Open/Closed Principle (OCP) của SOLID.

Hiện nay mỗi lần bổ sung một loại sản phẩm mới, lập trình viên phải sửa trực tiếp vào chuỗi if-else trong phương thức processOrder(), khiến hệ thống ngày càng khó bảo trì.

Yêu cầu:

1. Phân tích các vấn đề của đoạn mã hiện tại.
2. Giải thích vì sao đoạn mã vi phạm Open/Closed Principle.
3. Lựa chọn Design Pattern phù hợp (ưu tiên Strategy Pattern nếu thích hợp).
4. Refactor toàn bộ hệ thống.
5. Mỗi loại sản phẩm phải có một Strategy riêng.
6. OrderFulfillmentService không được chứa chuỗi if-else theo loại sản phẩm.
7. Khi bổ sung loại sản phẩm mới chỉ cần tạo Strategy mới mà không sửa logic xử lý chính.
8. Giữ nguyên nghiệp vụ hiện tại.
9. Sử dụng Java 17.
10. Trình bày đầy đủ source code và giải thích kiến trúc sau khi refactor.

Đây là mã nguồn cần refactor:


```
public class OrderFulfillmentService {
public FulfillmentResult processOrder(Order order, User customer) {
if (order.getPaymentStatus() != PaymentStatus.PAID) {
throw new RuntimeException("Order is not paid yet");
}

        for (OrderItem item : order.getItems()) {
            String type = item.getProductType();
            
            if (type.equals("DIGITAL_COURSE")) {
                System.out.println("Granting access to course ID: " + item.getProductId());
                System.out.println("Sending email with login credentials to " + customer.getEmail());
            } 
            else if (type.equals("PHYSICAL_STANDARD")) {
                System.out.println("Generating shipping label for standard delivery...");
                System.out.println("Deducting inventory in warehouse for item: " + item.getProductId());
            } 
            else if (type.equals("PHYSICAL_FRAGILE")) {
                System.out.println("Applying special bubble wrap packaging...");
                System.out.println("Booking specialized fragile courier for item: " + item.getProductId());
                System.out.println("Adding extra shipping insurance...");
            } 
            else {
                throw new RuntimeException("Product type not supported for fulfillment");
            }
        }

        order.setStatus("FULFILLED");
        return new FulfillmentResult(order.getId(), "SUCCESS");
    }
}


---

# 5. Giải thích vì sao Prompt được cải tiến

Prompt trên được xây dựng theo cấu trúc 5 thành phần:

| Thành phần       | Nội dung                                                |
|------------------|---------------------------------------------------------|
| Vai trò          | Senior Java Software Architect                          |
| Bối cảnh         | Hệ thống E-commerce đang vi phạm OCP                    |
| Mục tiêu         | Refactor bằng Strategy Pattern                          |
| Ràng buộc        | Không sửa vòng lặp chính khi thêm sản phẩm mới, Java 17 |
| Định dạng đầu ra | Phân tích, refactor và giải thích kiến trúc             |

Prompt đầy đủ giúp AI hiểu chính xác yêu cầu và sinh ra kết quả phù hợp hơn.

---

# 6. Quá trình trao đổi với AI

## Lượt 1

### User

```text



```
Bạn hãy đóng vai trò là một Senior Java Software Architect có nhiều kinh nghiệm thiết kế hệ thống Enterprise.

Bối cảnh:
Tôi đang bảo trì một hệ thống thương mại điện tử (E-commerce). Đoạn mã dưới đây xử lý nghiệp vụ hoàn tất đơn hàng nhưng đang vi phạm nguyên tắc Open/Closed Principle (OCP) của SOLID.

Hiện nay mỗi lần bổ sung một loại sản phẩm mới, lập trình viên phải sửa trực tiếp vào chuỗi if-else trong phương thức processOrder(), khiến hệ thống ngày càng khó bảo trì.

Yêu cầu:

1. Phân tích các vấn đề của đoạn mã hiện tại.
2. Giải thích vì sao đoạn mã vi phạm Open/Closed Principle.
3. Lựa chọn Design Pattern phù hợp (ưu tiên Strategy Pattern nếu thích hợp).
4. Refactor toàn bộ hệ thống.
5. Mỗi loại sản phẩm phải có một Strategy riêng.
6. OrderFulfillmentService không được chứa chuỗi if-else theo loại sản phẩm.
7. Khi bổ sung loại sản phẩm mới chỉ cần tạo Strategy mới mà không sửa logic xử lý chính.
8. Giữ nguyên nghiệp vụ hiện tại.
9. Sử dụng Java 17.
10. Trình bày đầy đủ source code và giải thích kiến trúc sau khi refactor.

Đây là mã nguồn cần refactor:
---

### AI

#### Phân tích

Đoạn mã hiện tại vi phạm Open/Closed Principle vì:

* Logic xử lý từng loại sản phẩm nằm trong một chuỗi if-else.
* Mỗi lần bổ sung loại sản phẩm mới đều phải chỉnh sửa processOrder().
* Service phụ thuộc trực tiếp vào ProductType.

Đề xuất:

Sử dụng **Strategy Pattern** để tách riêng từng nghiệp vụ xử lý.

Kiến trúc đề xuất:

```
FulfillmentStrategy
        ▲
        │
 ┌──────┼──────────────┐
 │      │              │
Digital Physical   Fragile
Strategy Strategy  Strategy

          ▲
          │
 StrategyFactory
          │
          ▼
OrderFulfillmentService
```

Mỗi loại sản phẩm sẽ có một Strategy riêng, Service chỉ cần lấy Strategy tương ứng để xử lý.

---


# 9. Kết luận

Việc áp dụng **Strategy Pattern** giúp tách biệt logic xử lý theo từng loại sản phẩm, loại bỏ chuỗi `if-else` dài trong
`OrderFulfillmentService` và đảm bảo tuân thủ nguyên tắc **Open/Closed Principle**. Hệ thống trở nên linh hoạt hơn, dễ
mở rộng khi xuất hiện loại sản phẩm mới, đồng thời nâng cao khả năng bảo trì và kiểm thử trong các dự án Java quy mô
lớn.

# PHẦN 2: XỬ LÝ NGOẠI LỆ TẬP TRUNG VỚI `@RestControllerAdvice`

## 2.3. Prompt 

```text
Bạn là một Senior Spring Boot Developer có nhiều kinh nghiệm xây dựng RESTful API.

Tôi gặp vấn đề trong chức năng đăng ký tài khoản.

Hiện tại Spring Data JPA ném ra DataIntegrityViolationException khi email hoặc username đã tồn tại trong MySQL.

Code hiện tại:

@Service
public class UserRegistrationService {
    private final UserRepository userRepository;

    public UserRegistrationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse registerNewUser(UserRegistrationRequest request) {
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(encryptPassword(request.getPassword()));

        User savedUser = userRepository.save(newUser);

        return mapToResponse(savedUser);
    }
}
```

Stack Trace:

```text
org.springframework.dao.DataIntegrityViolationException
...
Duplicate entry 'test@email.com' for key 'uk_user_email'
```

Yêu cầu:

1. Phân tích nguyên nhân hệ thống trả về HTTP 500.
2. Không sử dụng try-catch trong Service.
3. Áp dụng @RestControllerAdvice và @ExceptionHandler để xử lý ngoại lệ tập trung.
4. Thiết kế lớp ApiErrorResponse để thống nhất định dạng JSON.
5. Khi trùng email hoặc username phải trả về HTTP 409 Conflict.
6. Giải thích vì sao đây là cách làm đúng theo Separation of Concerns và Clean Architecture.
7. Cung cấp đầy đủ mã nguồn cho:

    * ApiErrorResponse
    * GlobalExceptionHandler
    * UserRegistrationService sau khi refactor
    * Ví dụ JSON Response.

```

---

## 2.4. Quá trình trao đổi với AI

### Lượt 1

**User**

(Sử dụng Prompt tối ưu ở trên)

---

**AI**

- Phân tích nguyên nhân lỗi.
- Chỉ ra DataIntegrityViolationException phát sinh tại tầng Persistence.
- Đề xuất sử dụng `@RestControllerAdvice` kết hợp `@ExceptionHandler`.
- Thiết kế lớp `ApiErrorResponse`.
- Không sử dụng `try-catch` trong Service.

---

### Lượt 2

**User**

Hãy sinh đầy đủ mã nguồn Java cho giải pháp trên và minh họa JSON trả về khi email bị trùng.

---

**AI**

Sinh các thành phần:

- ApiErrorResponse
- GlobalExceptionHandler
- UserRegistrationService
- JSON Response
- Giải thích nguyên nhân và lợi ích của giải pháp.

---

## 2.5. Cấu trúc thư mục

```

src
└── main
└── java
└── com.example.demo
│
├── controller
│ UserController.java
│
├── service
│ UserRegistrationService.java
│
├── repository
│ UserRepository.java
│
├── exception
│ ApiErrorResponse.java
│ GlobalExceptionHandler.java
│
└── model
User.java

````

---

## 2.6. Giải thích giải pháp

### Nguyên nhân gây lỗi

Khi email hoặc username bị trùng, MySQL vi phạm ràng buộc `UNIQUE`.

Hibernate chuyển lỗi này thành `ConstraintViolationException`.

Spring Data JPA tiếp tục chuyển thành `DataIntegrityViolationException`.

Do không có nơi xử lý ngoại lệ nên Exception được đẩy lên DispatcherServlet và Spring Boot trả về HTTP 500.

---

### Giải pháp

Sử dụng `@RestControllerAdvice` để bắt ngoại lệ tập trung.

Ưu điểm:

- Không cần viết `try-catch` ở từng Service.
- Mọi API đều trả về JSON cùng cấu trúc.
- Dễ mở rộng khi có thêm nhiều loại Exception.
- Giảm trùng lặp mã nguồn.
- Đúng nguyên tắc Separation of Concerns.

---

### Vì sao không nên dùng try-catch trong Service

Nếu xử lý bằng `try-catch`:

- Mỗi Service đều phải viết lại cùng một đoạn mã.
- Code dài và khó bảo trì.
- Dễ trả về các định dạng lỗi khác nhau giữa các API.
- Vi phạm nguyên tắc DRY (Don't Repeat Yourself).
- Khó mở rộng khi dự án có hàng chục hoặc hàng trăm API.

Trong khi đó, `@RestControllerAdvice` chỉ cần khai báo một lần và áp dụng cho toàn bộ Controller.

---

## 2.7. Kết quả mong muốn

Khi người dùng đăng ký bằng email đã tồn tại:

HTTP Status:

```text
409 Conflict
````

JSON Response:

```json
{
  "timestamp": "2026-06-29T15:30:21",
  "status": 409,
  "error": "Conflict",
  "message": "Email hoặc Username đã tồn tại.",
  "path": "/api/users/register"
}
```

Nếu xảy ra các lỗi khác, hệ thống vẫn trả về cùng định dạng JSON, giúp phía Frontend xử lý dễ dàng và thống nhất.

---

## 2.8. Kết luận

Giải pháp sử dụng `@RestControllerAdvice` và `@ExceptionHandler` giúp tách biệt hoàn toàn việc xử lý ngoại lệ khỏi
nghiệp vụ của Service, đảm bảo mọi lỗi đều được xử lý tập trung và trả về JSON thống nhất. Đây là cách triển khai phổ
biến trong các dự án Spring Boot thực tế, giúp hệ thống dễ bảo trì, dễ mở rộng và tuân thủ các nguyên tắc của Clean
Architecture cũng như Separation of Concerns.

# PHẦN 3 - THIẾT KẾ PROMPT PHÂN TÍCH HỆ THỐNG EDUMENTOR PLATFORM


# Prompt 1 - Đề xuất Tech Stack

```
Bạn hãy đóng vai trò là một Senior Software Architect có nhiều năm kinh nghiệm thiết kế hệ thống giáo dục trực tuyến quy mô lớn.

Bối cảnh:

Tôi đang xây dựng hệ thống EduMentor Platform theo kiến trúc Monolithic.

Các nghiệp vụ chính gồm:

- Quản lý Student
- Quản lý Mentor
- Quản lý Admin
- Quản lý Course
- Quản lý Skill
- Đặt lịch học 1-1 giữa Student và Mentor

Yêu cầu:

1. Đề xuất bộ Tech Stack phù hợp cho toàn bộ hệ thống.

Bao gồm:

- Backend Framework
- Java Version
- Database
- ORM
- Authentication & Authorization
- Build Tool
- Validation
- Logging
- API Documentation
- Cache
- Frontend
- Deployment

Đối với từng công nghệ hãy phân tích:

- Vai trò
- Ưu điểm
- Nhược điểm
- Lý do lựa chọn
- Có phù hợp với Monolithic Architecture hay không.

Cuối cùng hãy đề xuất kiến trúc tổng thể của hệ thống và giải thích lý do lựa chọn.
```

---

# Prompt 2 - Phân tích nghiệp vụ và thiết kế CSDL

```
Bạn hãy đóng vai trò là một System Analyst.

Bối cảnh:

EduMentor Platform có các nghiệp vụ sau:

- Student đăng ký tài khoản.
- Mentor đăng ký tài khoản.
- Mentor có nhiều kỹ năng có thể giảng dạy.
- Mentor tạo nhiều khóa học.
- Student tìm Mentor theo Skill.
- Student đặt lịch học trực tuyến với Mentor.

Yêu cầu:

1. Phân tích nghiệp vụ.

2. Xác định toàn bộ Entity của hệ thống.

3. Liệt kê đầy đủ các thuộc tính quan trọng của từng Entity.

4. Thiết kế quan hệ giữa các Entity.

Ràng buộc:

- Không được lưu Skill dưới dạng mảng String hoặc tags.
- Phải chuẩn hóa cơ sở dữ liệu.
- Nếu Mentor có nhiều Skill và một Skill có nhiều Mentor thì hãy thiết kế quan hệ phù hợp.
- Thiết kế phải tối ưu cho việc tìm kiếm Mentor theo Skill.

Cuối cùng hãy giải thích vì sao mô hình dữ liệu này dễ mở rộng khi bổ sung thêm Skill hoặc Course trong tương lai.
```

---

# Prompt 3 - Sinh mã PlantUML ERD

```
Bạn hãy đóng vai trò là Database Designer.

Dựa trên các Entity và quan hệ đã phân tích ở bước trước.

Hãy sinh mã PlantUML để vẽ sơ đồ ERD.

Yêu cầu:

- Hiển thị đầy đủ tất cả Entity.
- Khai báo Primary Key.
- Khai báo Foreign Key.
- Thể hiện đầy đủ các quan hệ:
  + One-to-One
  + One-to-Many
  + Many-to-Many
- Quan hệ giữa Mentor và Skill phải thông qua bảng trung gian MentorSkill.
- Có thể copy trực tiếp vào PlantUML để sinh sơ đồ.

Chỉ trả về mã PlantUML hoàn chỉnh, không cần giải thích thêm.
```

---

# Kết luận

Quá trình thiết kế Prompt được chia thành 3 bước nhằm giúp AI phân tích bài toán theo đúng quy trình thiết kế hệ thống:

* Prompt 1: Phân tích và lựa chọn Tech Stack phù hợp với kiến trúc Monolithic.
* Prompt 2: Bóc tách nghiệp vụ, xác định Entity, thuộc tính và thiết kế cơ sở dữ liệu chuẩn hóa.
* Prompt 3: Sinh mã PlantUML để tạo sơ đồ ERD hoàn chỉnh từ mô hình dữ liệu đã phân tích.

Việc chia nhỏ thành nhiều Prompt giúp AI đưa ra kết quả có cấu trúc, đầy đủ và sát với quy trình phân tích hệ thống trong thực tế.
