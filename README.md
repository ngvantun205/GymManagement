# Gym Management System (Java SE Console)

Tài liệu này hướng dẫn sử dụng chi tiết cho dự án Gym Management, một hệ thống console quản lý phòng gym bằng Java Core. Dự án được xây dựng theo kiến trúc phân tầng và tập trung vào các nguyên tắc OOP nâng cao như kế thừa, đa hình, abstract class, interface, generic và xử lý ngoại lệ.

## 1. Mục tiêu dự án

- Xây dựng một hệ thống quản lý phòng gym theo mô hình phân tầng (Layered Architecture).
- Rèn luyện OOP nâng cao: đóng gói, kế thừa, đa hình, interface, generic repository và exception handling.
- Thực hành quản lý dữ liệu bằng cách lưu trữ vào file CSV và khôi phục khi mở lại chương trình.
- Tạo giao diện console để thao tác trực tiếp với dữ liệu gói tập, thành viên và thẻ thành viên.

## 2. Yêu cầu môi trường

- JDK 17 trở lên.
- Terminal (cmd / PowerShell / bash) để biên dịch và chạy thủ công.
- IDE khuyến nghị: VS Code hoặc IntelliJ.

Kiểm tra Java:

    java -version
    javac -version

## 3. Cấu trúc thư mục

    src/
    ├── exception
    │   ├── BaseGymException.java
    │   ├── DuplicateException.java
    │   └── ExpiredMembershipCardException.java
    ├── GymManagement
    │   └── Main.java
    ├── model
    │   ├── GymPackage.java
    │   ├── Member.java
    │   ├── MembershipCard.java
    │   ├── NormalMember.java
    │   └── VipMember.java
    ├── repository
    │   ├── GenericRepository.java
    │   └── IRepository.java
    ├── service
    │   ├── GymPackageServiceImpl.java
    │   ├── IGymPackageService.java
    │   ├── IMemberService.java
    │   ├── IMembershipCardService.java
    │   ├── MemberServiceImpl.java
    │   └── MembershipCardServiceImpl.java
    ├── ui
    │   ├── ConsoleUI.java
    │   ├── GymPackageConsoleUI.java
    │   ├── MemberConsoleUI.java
    │   ├── MembershipCardConsoleUI.java
    │   └── ReadRequiredInput.java
    └── util
        └── FileHandler.java

## 4. Vai trò từng tầng

### 4.1 Tầng Model (Domain)

- Chứa các đối tượng nghiệp vụ cốt lõi: GymPackage, Member, NormalMember, VipMember và MembershipCard.
- Member là abstract class, cho phép các lớp con triển khai cách tính phí khác nhau.
- MembershipCard lưu trữ thông tin về thời gian hiệu lực và trạng thái kích hoạt của thẻ.

### 4.2 Tầng Repository (Data Access)

- Chuẩn hóa thao tác CRUD thông qua interface IRepository<T, ID>.
- GenericRepository<T, ID> dùng Map trong bộ nhớ để lưu trữ dữ liệu tạm thời.
- Có thể mở rộng sang lưu trữ bằng file hoặc database trong tương lai.

### 4.3 Tầng Service (Business)

- Chứa logic nghiệp vụ cho từng module:
  - tạo, đọc, cập nhật, xóa gói tập,
  - quản lý thông tin thành viên,
  - quản lý thẻ thành viên và trạng thái hoạt động.
- Là tầng trung gian giữa UI và Repository.

### 4.4 Tầng Exception (Error Handling)

- Chuẩn hóa lỗi nghiệp vụ riêng của hệ thống để tránh ném exception chung chung.
- Các exception như DuplicateException và ExpiredMembershipCardException giúp hệ thống phản hồi rõ ràng hơn.

### 4.5 Tầng Util (Hỗ trợ kỹ thuật)

- FileHandler cung cấp các phương thức đọc/ghi dữ liệu văn bản và CSV.
- Tách riêng khỏi business logic để dễ bảo trì và mở rộng.

### 4.6 Tầng UI (Presentation)

- ConsoleUI quản lý menu chính của chương trình.
- Các lớp GymPackageConsoleUI, MemberConsoleUI và MembershipCardConsoleUI xử lý nhập liệu và hiển thị dữ liệu cho người dùng.
- Main thực hiện dependency injection bằng cách khởi tạo service và UI.

## 5. Luồng chạy tổng quát

1. Main khởi tạo repository cho GymPackage, MembershipCard và Member.
2. Main khởi tạo các service tương ứng.
3. Main truyền service vào các console UI.
4. ConsoleUI chạy vòng lặp menu và nhận lựa chọn người dùng.
5. Service xử lý nghiệp vụ và gọi repository để CRUD.
6. Dữ liệu được tự động lưu xuống file CSV trong thư mục data.

## 6. Cách biên dịch và chạy

Từ thư mục gốc dự án:

Biên dịch:

    javac -d out $(find src -name "*.java")

Chạy chương trình:

    java -cp out GymManagement.Main

Gợi ý dọn file class sau khi thử:

    find src -name "*.class" -delete

## 7. Hướng dẫn sử dụng menu Console

Menu chính hiện có:

- 1. Manage gym package
- 2. Manage membership card
- 3. Manage member
- 0. Exit

Sau khi chọn một mục, hệ thống sẽ đi vào menu con tương ứng để:

- tạo mới gói tập,
- hiển thị danh sách gói tập,
- cập nhật/xóa gói tập,
- tạo và quản lý thẻ thành viên,
- tạo và quản lý hồ sơ thành viên.

## 8. Tài liệu tính năng Quản lý gói tập (đã triển khai)

### 8.1 Mục tiêu tính năng

- Cho phép quản trị viên thêm mới, xem, cập nhật và xóa gói tập tập luyện.
- Đảm bảo dữ liệu đầu vào hợp lệ trước khi lưu vào hệ thống.
- Tuân thủ đúng luồng Layered Architecture: UI -> Service -> Repository.

### 8.2 Các lớp tham gia

- UI:
  - GymPackageConsoleUI.handleCreateGymPackage()
  - GymPackageConsoleUI.handleListGymPackage()
  - GymPackageConsoleUI.handleUpdateGymPackage()
  - GymPackageConsoleUI.handleDeleteGymPackage()
- Service:
  - GymPackageServiceImpl.createGymPackage(...)
  - GymPackageServiceImpl.updateGymPackage(...)
  - GymPackageServiceImpl.deleteGymPackage(...)
- Repository:
  - GenericRepository.create(T entity)
  - GenericRepository.update(ID id, T entity)
  - GenericRepository.delete(ID id)
- Util:
  - FileHandler.writeToCsvFile(...)

### 8.3 Luồng xử lý chi tiết

1. Người dùng chọn chức năng quản lý gói tập từ menu chính.
2. UI đọc tên gói, số tháng sử dụng và giá tiền từ bàn phím.
3. Service tạo đối tượng GymPackage và gọi repository để lưu.
4. Dữ liệu được ghi xuống file CSV trong thư mục data.
5. Nếu dữ liệu không hợp lệ, hệ thống sẽ báo lỗi và từ chối thao tác.

### 8.4 Quy tắc validate hiện tại

- Tên gói tập bắt buộc nhập.
- Thời hạn gói phải lớn hơn 0.
- Giá tiền không được âm.
- ID gói tập phải là chuỗi không rỗng.

### 8.5 Exception có thể phát sinh

- IllegalArgumentException: dữ liệu đầu vào không hợp lệ.
- DuplicateException: ID bị trùng.
- IOException: lỗi đọc/ghi file.
- NotExistException: Lỗi không tìm thấy ID

### 8.6 Cơ chế ghi file CSV

- File đích mặc định: data/gymPackages.csv
- Dữ liệu được ghi đè toàn bộ snapshot hiện tại của danh sách gói tập sau mỗi thao tác CRUD.
- Nếu thư mục data chưa tồn tại, hệ thống sẽ tự tạo thư mục trước khi ghi.

## 9. Tài liệu tính năng Quản lý thành viên và thẻ thành viên

### 9.1 Mục tiêu tính năng

- Cho phép tạo hồ sơ thành viên thông thường hoặc VIP.
- Gắn thẻ thành viên với một gói tập và quản lý thời gian hiệu lực của thẻ.
- Hỗ trợ kích hoạt/khóa thẻ và hiển thị trạng thái thẻ rõ ràng.

### 9.2 Các lớp tham gia

- Model:
  - Member (abstract)
  - NormalMember
  - VipMember
  - MembershipCard
- Service:
  - MemberServiceImpl
  - MembershipCardServiceImpl
- UI:
  - MemberConsoleUI
  - MembershipCardConsoleUI

### 9.3 Luồng xử lý chi tiết

1. Người dùng chọn menu quản lý thành viên.
2. Hệ thống yêu cầu nhập thông tin cá nhân và loại thành viên.
3. Nếu là VIP, người dùng nhập discountRate.
4. Service tạo đối tượng thành viên và lưu vào repository.
5. Với thẻ thành viên, hệ thống tạo bản ghi với ngày bắt đầu, ngày kết thúc và trạng thái kích hoạt.
6. Dữ liệu được lưu vào file CSV tương ứng trong thư mục data.

### 9.4 Quy tắc validate hiện tại

- Tên, số điện thoại và email phải được nhập.
- VipMember có thể nhập tỷ lệ giảm giá từ 0 đến 1.
- MembershipCard phải có ngày bắt đầu và kết thúc hợp lệ.
- Trạng thái thẻ có thể là active hoặc inactive.

## 10. Quy ước kiến trúc bắt buộc khi mở rộng

- Không viết logic nghiệp vụ trực tiếp trong UI.
- Không cho UI gọi repository trực tiếp; phải thông qua service.
- Repository chỉ thực hiện CRUD, không cài business rules.
- Mọi lỗi nghiệp vụ nên dùng custom exception.
- Ưu tiên mở rộng qua interface để giảm phụ thuộc cứng.

## 11. Lỗi thường gặp và cách xử lý

- Lỗi ClassNotFound khi chạy Main:
  - Kiểm tra classpath và package name GymManagement.Main.

- Lỗi parse input trong menu:
  - Bọc parse bằng try-catch và yêu cầu nhập lại.

- Lỗi duplicate id:
  - Bắt DuplicateException tại UI để báo thân thiện.

- Lỗi đọc/ghi file CSV:
  - Kiểm tra thư mục data và quyền ghi file.

## 12. Định hướng nâng cấp sau template

- Thêm enum trạng thái thẻ và thành viên.
- Tách mapper riêng để chuyển đổi object <-> CSV line.
- Thay repository in-memory bằng repository đọc/ghi file chuyên sâu hơn.
- Bổ sung logging và báo cáo thống kê cho quản lý phòng gym.
