# Các công cụ

## 1. Flyway

- Giúp quản lý các phiên bản và lịch sử thay đổi db. Giúp đồng bộ db cho nhiều người tham gia dự án, hoặc đồng bộ trên các môi trường khác nhau (test, development, production, ...)

## 2. Spring Data JPA

- Spring Data JPA là một module của Spring Framework giúp Java Developer làm việc với cơ sở dữ liệu thông qua các Repository, giảm việc phải tự viết những câu SQL CRUD lặp đi lặp lại.

- EntityManager (trong hibernate) là một thành phần của JPA dùng để quản lý vòng đời của các Entity và làm việc với database. => open-in-view: true cho phép nó mở xuyên suốt httpRequest

- Persistence Context: Nơi theo dõi các Entity đang được xử lý thông qua Entity Manager

- Dirty Checking: cơ chế phát hiện entity bị thay đổi

- First-level cache

- Trang thái của Entity: Transient (Entity mới tạo, hibernate chưa quản lý), Managed (Đang được Persistence Context quản lý), Detached (Tùng đc quản lý nhưng đã tách khỏi Persistence Context)

- 


## 3. DOCKER (Vấn đề mỗi máy, mỗi môi trường mỗi phiên bản khác nhau)

- Docker là gì?: Docker là 1 nền tảng giúp đóng gói và chạy ứng dụng trong những mỗi trường độc lập. Được gọi là container.
 
- Container?: Là môi trường thực thi image, cung cấp môi trường cô lập hoàn toàn nhưng vẫn dùng chung kernel với hệ điều hành. (Khởi động, dừng, khởi động lại, xóa, tạo lại từ image) (là ngôi nhà được xây từ bảng thiết kế image)

- Image?: Là một bảng mẫu dùng để tạo container. (bản thiết kế ngôi nhà container)

- DockerFile: (Công thức tạo image), là file mô tả cách Docker xây dựng 1 image

- Docker Compose: Quản lý nhiều container. Nếu không có compose thì mih phải chạy từng container bằng nhiều lệnh docker run. Docker compose cho phép khai báo toàn bộ dịch vụ trong 1 file YAML.

- Volume: Lưu trữ dữ liệu độc lập, dù xóa container tạo lại nó sẽ nạp dữ liệu cũ vào (giải quyết khi xóa container không mất dữ liệu khách hàng)


## 4. Logger 

- Run test: ./mvnw -Dtest=LoggingIntegrationTest test

- Logger là công cụ giúp ứng dụng ghi lại những sự kiện xảy ra trong quá trình chạy.

- SLF4J: 

- Cấu trúc 1 bài test: (1. Arrange/2. Act/3. Assert)


- @SpringBootTest: là annotation của springboot yêu cầu Spring Boot tạo Application Context (Môi trường chưá và quản lý các Bean của ứng dụng).

## 5. TEST (UNIT TEST/INTEGRATION TEST/End-To-End Test)

- Unit Test: Kiểm tra một đơn vị logic nhỏ, thường là một method hoặc một class, độc lập với các thành phần bên ngoài.

- Integration Test: Kiểm tra nhiều thành phần khi chúng làm việc cùng nhau.

- End-To-End Test: Kiểm tra 1 luồng nghiệp vụ

- @BeforeEach: Yêu cầu chạy hàm trước @Test VD có hàm setup có annotation @BeforeEach thì mỗi lần chạy hàm có annotation @Test sẽ chạy setup trước


## 6. Exception

- Enum (Enumeration):là 1 kiểu dữ liệu trong java dùng định nghĩa tập hợp các giá trị cố định được xác định trước.

- Exception: là 1 đối tượng trong java đại diện cho 1 tình huống bất thường xảy ra trong quá trình thực thi chương trình.

- Try-catch: Java cung cấp để bắt và xử lý một số exception.

- Throw: dùng để chủ động ném ra một exception.

- GlobalExceptionHandler: Thay vì phải viết try catch xử lý exception ở từng controller mình dùng GlobalExceptionHandler để xử lý exception tập trung.

    @RestControllerAdvice: Đánh dấu một class có thể xử lý exception cho các Controller.

    @ExceptionHandler: Xác định phương thức xử lý một loại exception cụ thể.

- record là 1 kiểu khai báo class đặc biệt (từ java 16), giúp lưu trữ dữ liệu. Nó tự sinh Constructor, Getter, equals, hashcode, toString,...


## 7.

- @Enumerated(EnumType.STRING) dùng để làm gì? Java lưu Role dưới dạng Enum, nhưng PostgreSQL cần lưu dữ liệu xuống database. Vậy Enum sẽ được chuyển thành gì? => Lúc này nó sẽ cho db biết lưu dạng String

giải quyết vấn đề ánh xạ Enum Java sang database bằng tên, tránh phụ thuộc vào thứ tự khai báo Enum.

