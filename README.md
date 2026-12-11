# Hotel Booking System
## Hệ thống đặt phòng khách sạn trực tuyến

## Giới thiệu

Hotel Booking System là dự án xây dựng hệ thống hỗ trợ quản lý thông tin khách sạn và đặt phòng trực tuyến. Hệ thống được phát triển nhằm tạo ra một môi trường thuận tiện để khách hàng có thể tìm hiểu thông tin phòng, đăng ký tài khoản, đăng nhập và thực hiện các thao tác đặt phòng thông qua giao diện website.

Dự án sử dụng Java và Spring Boot để xây dựng phần xử lý nghiệp vụ phía máy chủ, kết hợp với MySQL để lưu trữ và quản lý dữ liệu. Thông qua việc kết hợp các công nghệ này, hệ thống hướng đến việc tổ chức dữ liệu một cách có cấu trúc, hỗ trợ xử lý các yêu cầu từ người dùng và duy trì thông tin đặt phòng trong cơ sở dữ liệu.

Khác với một chương trình chỉ hoạt động trên máy tính cá nhân, Hotel Booking System được định hướng theo mô hình ứng dụng web. Người dùng có thể truy cập hệ thống thông qua trình duyệt mà không cần cài đặt môi trường Java hoặc MySQL trên thiết bị của mình khi sử dụng bản website đã được triển khai.

Dự án cũng đã được thử nghiệm truy cập từ mạng Internet bên ngoài thông qua Cloudflare Tunnel. Quá trình thử nghiệm bao gồm truy cập trang đăng nhập, đăng ký tài khoản mới bằng email, đăng nhập và thực hiện đặt phòng. Thông tin đặt phòng tương ứng được ghi nhận trong bảng `bookings` của cơ sở dữ liệu MySQL.

## Mục tiêu của dự án

Các mục tiêu chính của Hotel Booking System bao gồm:

- Xây dựng một ứng dụng web hỗ trợ hoạt động tìm kiếm và đặt phòng khách sạn.
- Cung cấp cơ chế đăng ký tài khoản mới để người dùng có thể chủ động tạo tài khoản và sử dụng dịch vụ.
- Hỗ trợ đăng nhập bằng địa chỉ email và mật khẩu đã đăng ký.
- Tiếp nhận và xử lý thông tin đặt phòng từ người dùng.
- Lưu trữ thông tin tài khoản và đặt phòng trong cơ sở dữ liệu MySQL.
- Tổ chức chương trình theo mô hình phù hợp với ứng dụng Java Spring Boot.
- Thử nghiệm khả năng truy cập hệ thống từ các thiết bị và mạng Internet khác nhau.

Dự án tập trung vào việc xây dựng và kiểm tra các nghiệp vụ cơ bản của một hệ thống đặt phòng trực tuyến, đồng thời tạo điều kiện để tiếp tục mở rộng các chức năng trong tương lai.

## Công nghệ sử dụng

Các công nghệ chính được sử dụng trong dự án:

- **Java:** Ngôn ngữ lập trình chính, được sử dụng để xây dựng ứng dụng phía máy chủ.
- **Spring Boot:** Nền tảng phát triển ứng dụng Java, hỗ trợ tổ chức và triển khai các thành phần xử lý nghiệp vụ.
- **MySQL:** Hệ quản trị cơ sở dữ liệu quan hệ, đảm nhiệm việc lưu trữ thông tin người dùng và các giao dịch đặt phòng.
- **Maven:** Công cụ quản lý dự án và các thư viện phụ thuộc (nếu dự án sử dụng cấu hình Maven).
- **Cloudflare Tunnel:** Công cụ hỗ trợ tạo đường dẫn truy cập công khai đến ứng dụng đang chạy trên máy tính nội bộ trong quá trình thử nghiệm.

Ngoài ra, người dùng có thể sử dụng các trình duyệt phổ biến như Google Chrome, Microsoft Edge hoặc Mozilla Firefox để truy cập website.

## Yêu cầu môi trường

Để tải mã nguồn và chạy Hotel Booking System trên máy tính cá nhân, cần chuẩn bị các thành phần sau:

- Java Development Kit (JDK) với phiên bản tương thích được khai báo trong cấu hình dự án.
- Apache Maven hoặc Maven Wrapper đi kèm dự án.
- MySQL Server đã được cài đặt và có thể khởi động.
- Một công cụ phát triển Java như IntelliJ IDEA, Eclipse hoặc Visual Studio Code.
- Trình duyệt web để kiểm tra giao diện và các chức năng của hệ thống.
- Kết nối Internet để tải các thư viện phụ thuộc cần thiết trong lần chạy đầu tiên.

Trước khi bắt đầu, cần kiểm tra máy tính đã cài đặt Java và Maven hay chưa. Có thể mở Terminal hoặc PowerShell và sử dụng các lệnh:

```bash
java -version
```

```bash
mvn -version
```

Nếu các lệnh trả về thông tin phiên bản tương ứng, môi trường cơ bản đã sẵn sàng. Trường hợp sử dụng Maven Wrapper, có thể chạy dự án bằng tệp wrapper mà không cần cài đặt Maven độc lập, tùy theo cấu hình hiện có.

## Tải và cấu hình dự án

### 1. Tải mã nguồn

Truy cập repository GitHub của dự án Hotel Booking System.

Có thể tải mã nguồn bằng cách:

1. Mở repository trên GitHub.
2. Chọn nút **Code**.
3. Chọn **Download ZIP**.
4. Sau khi tải xuống, giải nén tệp ZIP vào thư mục mong muốn trên máy tính.

Nếu đã cài Git, có thể sử dụng lệnh:

```bash
git clone <REPOSITORY_URL>
```

Sau đó chuyển đến thư mục dự án:

```bash
cd <PROJECT_DIRECTORY>
```

Thư mục gốc cần có tệp cấu hình Maven `pom.xml` và thư mục mã nguồn `src` nếu dự án sử dụng cấu trúc Maven thông thường.

### 2. Kiểm tra cấu trúc dự án

Sau khi giải nén hoặc tải mã nguồn, kiểm tra các thành phần chính:

- `pom.xml`: Chứa thông tin cấu hình dự án và các thư viện phụ thuộc.
- `src/main/java`: Chứa các lớp Java và phần xử lý nghiệp vụ của ứng dụng.
- `src/main/resources`: Chứa các tài nguyên và tệp cấu hình.
- `src/test`: Có thể chứa mã nguồn phục vụ kiểm thử nếu dự án đã xây dựng phần này.

Cấu trúc thư mục thực tế có thể khác nhau tùy cách tổ chức mã nguồn. Không nên tự ý đổi tên hoặc di chuyển các thành phần khi chưa xác định được sự phụ thuộc giữa chúng.

### 3. Cấu hình cơ sở dữ liệu MySQL

Trước tiên, khởi động MySQL Server trên máy tính.

Mở MySQL Workbench hoặc công cụ quản lý MySQL tương đương, sau đó kiểm tra kết nối và chuẩn bị cơ sở dữ liệu theo cấu hình của dự án.

Tiếp theo, mở tệp cấu hình `application.properties` hoặc `application.yml` trong thư mục `src/main/resources`.

Đối với cấu hình sử dụng `application.properties`, thông tin kết nối MySQL thường có dạng:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/<DATABASE_NAME>
spring.datasource.username=<MYSQL_USERNAME>
spring.datasource.password=<MYSQL_PASSWORD>
```

Trong đó:

- `localhost:3306` là địa chỉ và cổng MySQL mặc định trong môi trường nội bộ.
- `<DATABASE_NAME>` là tên cơ sở dữ liệu của dự án.
- `<MYSQL_USERNAME>` là tài khoản sử dụng để kết nối MySQL.
- `<MYSQL_PASSWORD>` là mật khẩu tương ứng.

Các giá trị trên chỉ mang tính minh họa. Cần thay thế bằng thông tin kết nối thực tế của dự án.

Nếu dự án sử dụng biến môi trường để lưu thông tin kết nối, cần thiết lập đúng các biến được khai báo trong cấu hình ứng dụng.

**Lưu ý:** Không đưa mật khẩu MySQL, thông tin tài khoản quản trị hoặc các khóa bí mật vào repository GitHub công khai. Các thông tin này cần được quản lý riêng trên máy triển khai.

### 4. Kiểm tra cơ sở dữ liệu

Sau khi cấu hình kết nối, mở MySQL Workbench và kiểm tra database của dự án.

Có thể sử dụng:

```sql
SHOW DATABASES;
```

Sau khi xác định đúng database, chọn cơ sở dữ liệu:

```sql
USE <DATABASE_NAME>;
```

Tiếp tục kiểm tra các bảng:

```sql
SHOW TABLES;
```

Trong đó, bảng `bookings` được sử dụng để lưu trữ thông tin đặt phòng. Các bảng khác cần được đối chiếu với cấu trúc thực tế của dự án.

Đảm bảo cơ sở dữ liệu đã có đầy đủ cấu trúc cần thiết trước khi khởi động ứng dụng. Nếu dự án có hướng dẫn khởi tạo hoặc dữ liệu mẫu riêng, cần thực hiện theo hướng dẫn đó.

## Chạy chương trình

Sau khi chuẩn bị Java, Maven và MySQL, có thể khởi động Hotel Booking System bằng các phương pháp sau.

### Cách 1: Sử dụng IntelliJ IDEA hoặc Eclipse

1. Mở IDE đã cài đặt.
2. Chọn chức năng Import hoặc Open Project.
3. Chọn thư mục gốc chứa dự án.
4. Nếu IDE nhận diện dự án Maven, chờ quá trình tải và đồng bộ các thư viện phụ thuộc hoàn tất.
5. Mở lớp khởi chạy ứng dụng Spring Boot có phương thức `main`.
6. Chọn Run để khởi động chương trình.

Trong quá trình khởi động, theo dõi cửa sổ Console để kiểm tra các thông báo. Nếu ứng dụng khởi động thành công, Spring Boot sẽ hiển thị thông tin máy chủ web đã được khởi chạy và cổng đang sử dụng.

### Cách 2: Sử dụng Maven

Mở Terminal hoặc PowerShell tại thư mục gốc dự án.

Tải các thư viện và biên dịch chương trình:

```bash
mvn clean install
```

Sau khi quá trình hoàn tất, chạy ứng dụng:

```bash
mvn spring-boot:run
```

Nếu dự án có Maven Wrapper, có thể sử dụng lệnh tương ứng trên Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Đối với các hệ điều hành sử dụng cú pháp thực thi shell:

```bash
./mvnw spring-boot:run
```

Khi ứng dụng khởi động thành công, mở trình duyệt và truy cập:

```text
http://localhost:8080
```

Nếu dự án sử dụng cổng hoặc đường dẫn truy cập khác, cần thay đổi địa chỉ cho phù hợp với cấu hình hiện tại.

Trang đăng nhập có thể được truy cập tại đường dẫn:

```text
http://localhost:8080/login
```

Đây là địa chỉ sử dụng trong môi trường chạy cục bộ với cấu hình cổng mặc định được minh họa.

## Hướng dẫn sử dụng

### 1. Truy cập website

Sau khi ứng dụng khởi động thành công, người dùng mở trình duyệt và nhập địa chỉ website.

Tùy theo cấu hình, người dùng có thể truy cập trang chủ hoặc trang đăng nhập. Đối với bản chạy cục bộ, địa chỉ thường sử dụng là `http://localhost:8080`.

Người dùng có thể truy cập trang đăng nhập để sử dụng tài khoản hiện có hoặc chuyển sang chức năng đăng ký để tạo tài khoản mới.

### 2. Đăng ký tài khoản

Đối với người chưa có tài khoản, hệ thống cung cấp chức năng đăng ký mới.

Các bước thực hiện:

1. Mở trang đăng nhập.
2. Chọn chức năng Register hoặc Sign Up nếu được hiển thị.
3. Nhập địa chỉ email theo yêu cầu của biểu mẫu.
4. Nhập mật khẩu và các thông tin cần thiết khác.
5. Kiểm tra lại dữ liệu đã nhập.
6. Gửi biểu mẫu đăng ký và chờ hệ thống phản hồi.

Nếu thông tin hợp lệ, hệ thống sẽ tiếp nhận yêu cầu và tạo tài khoản tương ứng.

Mỗi tài khoản cần sử dụng địa chỉ email phù hợp với yêu cầu của hệ thống. Người dùng nên lưu lại thông tin đăng nhập để sử dụng trong những lần truy cập tiếp theo.

### 3. Đăng nhập

Sau khi đăng ký thành công, người dùng có thể đăng nhập bằng email và mật khẩu đã đăng ký.

Các bước thực hiện:

1. Mở trang Login.
2. Nhập địa chỉ email.
3. Nhập mật khẩu.
4. Nhấn nút đăng nhập.
5. Chờ hệ thống xác thực và chuyển đến giao diện sử dụng tương ứng.

Nếu thông tin không chính xác, cần kiểm tra lại email và mật khẩu. Trường hợp tài khoản chưa được tạo thành công, người dùng cần thực hiện lại quy trình đăng ký.

### 4. Xem thông tin phòng

Sau khi đăng nhập, người dùng có thể truy cập khu vực hiển thị danh sách phòng theo chức năng được triển khai trong hệ thống.

Khi lựa chọn phòng, nên kiểm tra các thông tin như mã phòng, loại phòng, mức giá và tình trạng phòng nếu giao diện cung cấp.

Thông tin phòng là cơ sở để người dùng lựa chọn dịch vụ phù hợp với nhu cầu lưu trú của mình.

### 5. Thực hiện đặt phòng

Đây là một trong những chức năng nghiệp vụ quan trọng của Hotel Booking System.

Quy trình cơ bản:

1. Đăng nhập bằng tài khoản khách hàng.
2. Mở danh sách phòng.
3. Chọn phòng cần đặt.
4. Nhập các thông tin liên quan đến thời gian lưu trú theo biểu mẫu.
5. Kiểm tra lại thông tin đặt phòng.
6. Gửi yêu cầu đặt phòng.
7. Chờ hệ thống xử lý và hiển thị kết quả.

Khi yêu cầu được xử lý thành công, thông tin tương ứng sẽ được ghi nhận trong cơ sở dữ liệu MySQL, tại bảng `bookings`.

Người dùng nên kiểm tra lại thông tin đặt phòng sau khi thao tác để bảo đảm dữ liệu được ghi nhận đúng.

## Sử dụng theo vai trò

Hotel Booking System hướng đến việc phục vụ người dùng bên ngoài thông qua tài khoản đăng ký và đăng nhập. Có thể phân biệt các nhóm sử dụng như sau, tùy theo chức năng và quyền hạn được cấu hình trong phiên bản triển khai:

- **Khách truy cập (Guest):** Truy cập website, tìm hiểu thông tin và sử dụng các chức năng công khai mà không cần đăng nhập.
- **Khách hàng (Customer):** Đăng ký tài khoản bằng email, đăng nhập, xem thông tin phòng và thực hiện các thao tác đặt phòng.
- **Quản trị viên (Administrator):** Sử dụng các chức năng quản lý hệ thống nếu phiên bản triển khai có hỗ trợ vai trò quản trị.

Tài khoản được tạo thông qua biểu mẫu đăng ký công khai cần được giới hạn ở quyền khách hàng theo cơ chế phân quyền của ứng dụng. Người dùng không được tự ý đăng ký tài khoản quản trị thông qua biểu mẫu dành cho khách hàng.

Các chức năng quản trị, nếu có, cần được sử dụng bằng tài khoản được cấp riêng và tuân theo quyền hạn đã thiết lập.

## Kiểm tra dữ liệu đặt phòng

Thông tin đặt phòng sau khi được hệ thống tiếp nhận cần được lưu trữ trong MySQL để phục vụ việc truy xuất và quản lý.

Có thể mở MySQL Workbench, chọn database của dự án và chạy:

```sql
SHOW TABLES;
```

Kiểm tra bảng đặt phòng:

```sql
DESCRIBE bookings;
```

Để xem dữ liệu được lưu trong bảng:

```sql
SELECT * FROM bookings;
```

Khi kiểm tra, có thể đối chiếu bản ghi mới với thao tác đặt phòng vừa thực hiện trên website.

Không nên chia sẻ công khai các thông tin nhạy cảm của khách hàng hoặc dữ liệu xác thực. Khi trình diễn, chỉ nên sử dụng dữ liệu thử nghiệm.

## Truy cập công khai qua Internet

Ngoài phương thức chạy trên máy tính cá nhân, hệ thống đã được thử nghiệm truy cập từ Internet bên ngoài thông qua Cloudflare Quick Tunnel.

Đường dẫn demo hiện tại:

[Hotel Booking System – Trang đăng nhập](https://openings-constant-route-valuation.trycloudflare.com/login)

Người dùng có thể mở đường dẫn bằng trình duyệt trên máy tính hoặc điện thoại. Trong quá trình thử nghiệm, hệ thống đã hỗ trợ các thao tác truy cập trang đăng nhập, đăng ký tài khoản mới bằng email, đăng nhập và đặt phòng. Bản ghi đặt phòng tương ứng cũng đã được xác nhận trong MySQL.

**Lưu ý quan trọng về bản demo:**

- Đường dẫn Cloudflare Quick Tunnel là đường dẫn thử nghiệm tạm thời.
- Máy tính lưu trữ ứng dụng cần được bật và có kết nối Internet.
- MySQL và Spring Boot phải tiếp tục hoạt động.
- Cửa sổ Terminal chạy Cloudflare Tunnel không được đóng trong thời gian sử dụng.
- Khi Tunnel bị dừng, đường dẫn công khai sẽ không còn truy cập được.
- Khi tạo Tunnel mới, địa chỉ truy cập có thể thay đổi.

Do đó, đường dẫn demo không phải địa chỉ hosting cố định và không được bảo đảm hoạt động liên tục.

## Khi gặp lỗi

Trong quá trình cài đặt và sử dụng, người dùng có thể gặp một số vấn đề sau:

- **Không truy cập được localhost:** Kiểm tra ứng dụng Spring Boot đã khởi động hay chưa, đồng thời xác nhận cổng truy cập có chính xác không.
- **Không kết nối được MySQL:** Kiểm tra MySQL Server, tên database, tài khoản kết nối, mật khẩu và cấu hình trong `application.properties` hoặc `application.yml`.
- **Maven báo thiếu thư viện:** Kiểm tra kết nối Internet, cấu hình Maven và thực hiện lại quá trình tải phụ thuộc.
- **Không đăng ký được tài khoản:** Kiểm tra email, dữ liệu biểu mẫu và thông báo lỗi trong giao diện hoặc Terminal.
- **Không đăng nhập được:** Xác nhận email và mật khẩu đã sử dụng khi đăng ký, đồng thời kiểm tra trạng thái tài khoản.
- **Không đặt được phòng:** Kiểm tra các thông tin bắt buộc, lựa chọn phòng và phản hồi từ hệ thống. Nếu lỗi tiếp tục xuất hiện, cần xem log ứng dụng.
- **Cloudflare không truy cập được website:** Kiểm tra cửa sổ Tunnel, trạng thái Spring Boot và cổng localhost mà Tunnel đang chuyển tiếp.
- **Đường dẫn demo không còn hoạt động:** Có thể Tunnel đã bị dừng hoặc URL đã thay đổi. Cần khởi động lại Cloudflare Tunnel để tạo đường dẫn mới.

Khi cần chẩn đoán, nên kiểm tra thông báo trong Terminal của Spring Boot trước, sau đó mới kiểm tra cơ sở dữ liệu hoặc cấu hình mạng.

## Lưu ý về bảo mật và dữ liệu

Hotel Booking System được thiết kế để có thể tiếp nhận truy cập từ Internet trong quá trình thử nghiệm. Vì vậy, người vận hành cần chú ý bảo vệ thông tin tài khoản và dữ liệu khách hàng.

Không chia sẻ mật khẩu quản trị, thông tin kết nối MySQL hoặc các tệp cấu hình chứa thông tin bí mật lên repository công khai. Không mở trực tiếp cổng MySQL cho toàn bộ Internet.

Đối với bản thử nghiệm, nên sử dụng tài khoản và dữ liệu mẫu, tránh nhập thông tin cá nhân hoặc thông tin thanh toán thật. Người vận hành cũng cần kiểm tra cơ chế xác thực và phân quyền trước khi cho phép nhiều người sử dụng.

Cloudflare Quick Tunnel chỉ phục vụ mục đích kiểm thử và trình diễn. Nếu muốn hệ thống hoạt động liên tục, cần triển khai ứng dụng lên máy chủ Internet phù hợp, cấu hình tên miền, HTTPS, cơ sở dữ liệu và cơ chế sao lưu.

## Phạm vi và định hướng phát triển

Phiên bản hiện tại tập trung vào các nghiệp vụ cơ bản của hệ thống đặt phòng trực tuyến, đặc biệt là truy cập website, đăng ký tài khoản, đăng nhập, đặt phòng và lưu trữ thông tin trong MySQL.

Trong tương lai, hệ thống có thể được tiếp tục hoàn thiện thông qua việc mở rộng chức năng quản lý khách hàng, quản lý phòng, quản lý đặt phòng, theo dõi trạng thái lưu trú, thanh toán và các công cụ hỗ trợ quản trị.

Bên cạnh đó, có thể cải thiện giao diện trên thiết bị di động, tăng cường bảo mật, bổ sung kiểm thử tự động và tối ưu hoạt động khi có nhiều người dùng truy cập.

Việc triển khai trên máy chủ độc lập cũng là một hướng phát triển nhằm duy trì khả năng truy cập công khai ổn định hơn, thay cho phương án Tunnel tạm thời đang sử dụng.

## Kết luận

Hotel Booking System là dự án ứng dụng Java Spring Boot và MySQL trong việc xây dựng một hệ thống đặt phòng khách sạn trực tuyến. Thông qua dự án, các kiến thức về lập trình Java, xử lý nghiệp vụ phía máy chủ, quản lý cơ sở dữ liệu và triển khai ứng dụng web được vận dụng vào một bài toán thực tế.

Quá trình thử nghiệm truy cập từ Internet, đăng ký tài khoản mới, đăng nhập và thực hiện đặt phòng cho thấy hệ thống có thể hoạt động thông qua một đường dẫn công khai trong môi trường thử nghiệm.

Dự án là nền tảng để tiếp tục nghiên cứu, hoàn thiện và mở rộng các chức năng trong tương lai.
