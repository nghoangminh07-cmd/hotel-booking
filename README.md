# Hotel Booking System
## Hệ thống đặt phòng khách sạn trực tuyến

## Giới thiệu

Hotel Booking System là dự án xây dựng hệ thống hỗ trợ quản lý và đặt phòng khách sạn thông qua nền tảng web. Hệ thống hướng đến việc cung cấp một môi trường thuận tiện để người dùng tìm hiểu thông tin phòng, đăng ký tài khoản, đăng nhập và thực hiện các thao tác đặt phòng trực tuyến.

Dự án được phát triển bằng ngôn ngữ Java, sử dụng Spring Boot làm nền tảng xử lý phía máy chủ và MySQL làm hệ quản trị cơ sở dữ liệu. Các thành phần được tổ chức nhằm hỗ trợ tiếp nhận yêu cầu từ người dùng, xử lý nghiệp vụ và lưu trữ thông tin trong cơ sở dữ liệu.

Hotel Booking System không chỉ được xây dựng để chạy trên máy tính của người phát triển mà còn được thử nghiệm triển khai lên môi trường Internet. Thông qua Cloudflare Quick Tunnel, hệ thống có thể tạo một đường dẫn công khai để người dùng truy cập bằng trình duyệt trên máy tính hoặc điện thoại mà không cần tải mã nguồn hay cài đặt môi trường lập trình.

Trong quá trình thử nghiệm truy cập công khai, các chức năng đăng ký tài khoản bằng email, đăng nhập và đặt phòng đã được thực hiện thành công từ một thiết bị sử dụng mạng Internet bên ngoài. Thông tin đặt phòng tương ứng cũng đã được xác nhận lưu trữ trong bảng `bookings` của cơ sở dữ liệu MySQL.

## Truy cập và sử dụng website

### 1. Dành cho người dùng không có tài khoản GitHub

Người dùng có thể truy cập trực tiếp Hotel Booking System thông qua đường dẫn website bên dưới.

**Đường dẫn truy cập:**

[Truy cập Hotel Booking System](https://openings-constant-route-valuation.trycloudflare.com/login)

Bạn không cần:
- Có tài khoản GitHub.
- Tải mã nguồn dự án.
- Cài đặt Java hoặc Maven.
- Cài đặt MySQL trên thiết bị sử dụng.
- Kết nối với mạng nội bộ của người phát triển.

Chỉ cần một thiết bị có trình duyệt web và kết nối Internet.

**Lưu ý:** Người dùng vẫn cần tạo tài khoản khách hàng để sử dụng các chức năng yêu cầu đăng nhập, đặc biệt là đặt phòng.

### 2. Hướng dẫn đăng ký tài khoản mới

Nếu chưa có tài khoản, người dùng có thể tự đăng ký trực tiếp trên website mà không cần được quản trị viên cấp tài khoản trước.

Các bước thực hiện:

1. Mở đường dẫn Hotel Booking System ở phía trên.
2. Tại trang đăng nhập, tìm và chọn chức năng đăng ký tài khoản (Register/Sign Up).
3. Nhập địa chỉ email theo yêu cầu của biểu mẫu.
4. Nhập mật khẩu và các thông tin cần thiết khác.
5. Kiểm tra lại thông tin đã nhập.
6. Gửi biểu mẫu đăng ký và chờ hệ thống xử lý.
7. Sau khi đăng ký thành công, quay lại trang đăng nhập để sử dụng tài khoản mới.

Mỗi người dùng nên sử dụng một địa chỉ email hợp lệ và thông tin đăng nhập riêng. Không sử dụng mật khẩu quan trọng đang được dùng cho các dịch vụ cá nhân khác khi trải nghiệm bản demo.

### 3. Hướng dẫn đăng nhập

Sau khi có tài khoản, người dùng thực hiện đăng nhập bằng email và mật khẩu đã đăng ký.

1. Mở trang đăng nhập của hệ thống.
2. Nhập địa chỉ email.
3. Nhập mật khẩu tương ứng.
4. Chọn nút đăng nhập (Login).
5. Chờ hệ thống xác thực thông tin.
6. Khi đăng nhập thành công, hệ thống sẽ chuyển đến giao diện sử dụng tương ứng.

Nếu không đăng nhập được, hãy kiểm tra lại email, mật khẩu và trạng thái tài khoản.

### 4. Hướng dẫn đặt phòng

Sau khi đăng nhập, người dùng có thể sử dụng các chức năng đặt phòng được cung cấp trên giao diện.

Quy trình cơ bản:

1. Mở khu vực hiển thị danh sách phòng.
2. Tìm hiểu thông tin các phòng được hệ thống cung cấp.
3. Lựa chọn phòng phù hợp với nhu cầu.
4. Nhập các thông tin đặt phòng theo biểu mẫu, bao gồm thời gian lưu trú và những thông tin bắt buộc khác.
5. Kiểm tra lại thông tin đã nhập.
6. Gửi yêu cầu đặt phòng.
7. Chờ hệ thống xử lý và hiển thị kết quả.

Khi yêu cầu được xử lý thành công, thông tin đặt phòng sẽ được ghi nhận trong hệ thống. Người dùng nên kiểm tra thông báo xác nhận hoặc thông tin đặt phòng trên giao diện sau khi hoàn tất thao tác.

**Lưu ý:** Đây là phiên bản demo phục vụ mục đích học tập và thử nghiệm. Không sử dụng hệ thống để cung cấp thông tin thanh toán thật hoặc thực hiện các giao dịch tài chính ngoài phạm vi được hỗ trợ.

### 5. Lưu ý về đường dẫn demo

Website hiện được công khai bằng Cloudflare Quick Tunnel, do đó đường dẫn truy cập có một số đặc điểm:

- Đường dẫn chỉ hoạt động khi ứng dụng Spring Boot, cơ sở dữ liệu MySQL và Cloudflare Tunnel vẫn đang chạy.
- Máy tính đang lưu trữ ứng dụng cần được bật và có kết nối Internet.
- Khi người vận hành dừng Tunnel, người dùng bên ngoài sẽ không thể truy cập website.
- Khi tạo Tunnel mới, địa chỉ công khai có thể thay đổi.
- Đây là đường dẫn thử nghiệm, không phải tên miền cố định hoặc dịch vụ hosting được bảo đảm hoạt động liên tục.

Nếu đường dẫn không truy cập được, có thể bản demo đang tạm ngừng hoạt động. Người dùng có thể thử lại khi hệ thống được khởi động trở lại.

## Mục tiêu của dự án

Hotel Booking System được xây dựng với các mục tiêu chính:

- Tạo một hệ thống hỗ trợ đặt phòng khách sạn thông qua giao diện web.
- Cho phép người dùng tự đăng ký tài khoản bằng email.
- Hỗ trợ đăng nhập và sử dụng các chức năng dành cho khách hàng.
- Cung cấp khả năng xem thông tin phòng và gửi yêu cầu đặt phòng.
- Lưu trữ thông tin tài khoản và đặt phòng trong cơ sở dữ liệu MySQL.
- Sử dụng Java Spring Boot để xử lý các yêu cầu và nghiệp vụ phía máy chủ.
- Kiểm tra khả năng truy cập ứng dụng từ các thiết bị và mạng Internet bên ngoài.

Dự án cũng là cơ hội vận dụng kiến thức về lập trình Java, xây dựng ứng dụng web, kết nối cơ sở dữ liệu và triển khai phần mềm trong môi trường thực tế.

## Công nghệ sử dụng

Các công nghệ chính được sử dụng trong dự án:

- **Java:** Ngôn ngữ lập trình chính được sử dụng để xây dựng hệ thống.
- **Spring Boot:** Nền tảng phát triển ứng dụng Java phía máy chủ, hỗ trợ xử lý các yêu cầu và nghiệp vụ.
- **MySQL:** Hệ quản trị cơ sở dữ liệu quan hệ, lưu trữ thông tin người dùng và đặt phòng.
- **Apache Maven:** Công cụ quản lý dự án, biên dịch chương trình và các thư viện phụ thuộc.
- **Cloudflare Tunnel:** Công cụ hỗ trợ công khai tạm thời ứng dụng đang chạy trên máy tính nội bộ để truy cập từ Internet.

Người dùng cuối không cần cài đặt các công nghệ trên để sử dụng bản website đã được triển khai thử nghiệm.

## Hướng dẫn dành cho người muốn tải mã nguồn

Phần này dành cho những người muốn tìm hiểu cấu trúc chương trình, chạy ứng dụng trên máy tính cá nhân hoặc tiếp tục phát triển các chức năng của dự án.

### 1. Yêu cầu môi trường

Trước khi chạy dự án, cần chuẩn bị:

- Java Development Kit (JDK) với phiên bản tương thích với cấu hình dự án.
- Apache Maven hoặc Maven Wrapper đi kèm dự án.
- MySQL Server.
- MySQL Workbench hoặc một công cụ quản lý cơ sở dữ liệu tương đương.
- IntelliJ IDEA, Eclipse hoặc Visual Studio Code có hỗ trợ phát triển Java.
- Kết nối Internet để tải các thư viện phụ thuộc khi cần thiết.

Có thể kiểm tra môi trường Java và Maven bằng các lệnh:

```bash
java -version
```

```bash
mvn -version
```

Nếu các lệnh hiển thị thông tin phiên bản tương ứng, môi trường cơ bản đã sẵn sàng.

### 2. Tải mã nguồn từ GitHub

Truy cập repository GitHub của Hotel Booking System.

Có hai cách tải mã nguồn:

**Cách 1: Download ZIP**

1. Mở repository trên GitHub.
2. Chọn nút Code.
3. Chọn Download ZIP.
4. Chờ quá trình tải hoàn tất.
5. Giải nén tệp ZIP vào thư mục mong muốn.

**Cách 2: Sử dụng Git**

Nếu máy tính đã cài đặt Git, mở Terminal hoặc PowerShell và thực hiện:

```bash
git clone <REPOSITORY_URL>
```

Sau đó chuyển đến thư mục dự án:

```bash
cd <PROJECT_DIRECTORY>
```

Trong đó, `<REPOSITORY_URL>` là địa chỉ repository thực tế và `<PROJECT_DIRECTORY>` là thư mục mã nguồn sau khi tải xuống.

### 3. Kiểm tra cấu trúc dự án

Sau khi giải nén hoặc tải mã nguồn, kiểm tra các thành phần chính:

- `pom.xml`: Tệp cấu hình Maven, chứa thông tin dự án và các thư viện phụ thuộc.
- `src/main/java`: Chứa mã nguồn Java và các thành phần xử lý nghiệp vụ.
- `src/main/resources`: Chứa các tài nguyên và tệp cấu hình của ứng dụng.
- `src/test`: Có thể chứa mã nguồn phục vụ kiểm thử nếu dự án đã xây dựng phần này.

Cấu trúc thực tế có thể có thêm các thư mục hoặc tệp khác tùy cách tổ chức chương trình.

Không nên tự ý đổi tên hoặc di chuyển các tệp cấu hình và thư mục mã nguồn khi chưa xác định được mối liên hệ giữa chúng.

### 4. Cấu hình MySQL

Trước tiên, khởi động MySQL Server trên máy tính.

Mở MySQL Workbench, kiểm tra kết nối đến máy chủ cơ sở dữ liệu và xác định database cần sử dụng.

Tiếp theo, mở tệp cấu hình ứng dụng trong thư mục `src/main/resources`. Tùy theo dự án, tệp này có thể là `application.properties` hoặc `application.yml`.

Ví dụ cấu hình kết nối MySQL trong `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/<DATABASE_NAME>
spring.datasource.username=<MYSQL_USERNAME>
spring.datasource.password=<MYSQL_PASSWORD>
```

Trong đó:

- `localhost:3306`: Địa chỉ và cổng MySQL trong môi trường cục bộ.
- `<DATABASE_NAME>`: Tên database của dự án.
- `<MYSQL_USERNAME>`: Tài khoản kết nối MySQL.
- `<MYSQL_PASSWORD>`: Mật khẩu tương ứng.

Các giá trị trên chỉ mang tính minh họa. Cần sử dụng đúng thông tin và cấu hình được cung cấp trong mã nguồn dự án.

Nếu dự án có tệp SQL khởi tạo database hoặc hướng dẫn tạo bảng riêng, hãy thực hiện theo tài liệu đi kèm. Không tự ý tạo các bảng có cấu trúc khác với thiết kế của ứng dụng.

**Lưu ý bảo mật:** Không đưa mật khẩu MySQL hoặc thông tin kết nối nhạy cảm lên repository GitHub công khai. Những thông tin này cần được lưu trữ riêng trên máy chạy ứng dụng.

### 5. Kiểm tra cơ sở dữ liệu

Sau khi cấu hình MySQL, mở SQL Editor trong MySQL Workbench và kiểm tra các database:

```sql
SHOW DATABASES;
```

Chọn database của dự án:

```sql
USE <DATABASE_NAME>;
```

Kiểm tra các bảng:

```sql
SHOW TABLES;
```

Trong phiên bản đã thử nghiệm, bảng `bookings` được sử dụng để lưu trữ thông tin đặt phòng.

Có thể kiểm tra cấu trúc bảng bằng lệnh:

```sql
DESCRIBE bookings;
```

Để xem các bản ghi đặt phòng:

```sql
SELECT * FROM bookings;
```

Việc kiểm tra cơ sở dữ liệu giúp xác nhận các thao tác trên website đã được ghi nhận và lưu trữ đúng theo cấu trúc của dự án.

## Chạy chương trình

Sau khi chuẩn bị Java, Maven và MySQL, có thể khởi chạy ứng dụng bằng IDE hoặc Terminal.

### Cách 1: Sử dụng IntelliJ IDEA hoặc Eclipse

1. Mở IDE.
2. Chọn chức năng Open hoặc Import Project.
3. Chọn thư mục gốc của Hotel Booking System.
4. Chờ IDE nhận diện cấu hình Maven và tải các thư viện cần thiết.
5. Tìm lớp khởi chạy ứng dụng Spring Boot có phương thức `main`.
6. Chọn Run để khởi động chương trình.
7. Theo dõi cửa sổ Console để kiểm tra trạng thái khởi động.

Nếu ứng dụng khởi động thành công, Spring Boot sẽ hiển thị thông báo tương ứng với máy chủ web và cổng đang sử dụng.

### Cách 2: Sử dụng Maven

Mở Terminal hoặc PowerShell tại thư mục gốc dự án.

Biên dịch và kiểm tra các thành phần:

```bash
mvn clean install
```

Khởi chạy ứng dụng:

```bash
mvn spring-boot:run
```

Nếu sử dụng Maven Wrapper trên Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Trên Linux hoặc macOS:

```bash
./mvnw spring-boot:run
```

Chỉ sử dụng lệnh Maven Wrapper nếu repository có cung cấp các tệp wrapper tương ứng.

### 3. Truy cập trên máy tính cá nhân

Sau khi chương trình khởi động thành công, mở trình duyệt và nhập địa chỉ:

```text
http://localhost:8080
```

Trang đăng nhập có thể được truy cập tại:

```text
http://localhost:8080/login
```

Các địa chỉ trên giả định ứng dụng đang sử dụng cổng 8080. Nếu cấu hình cổng khác, cần thay đổi địa chỉ tương ứng.

## Sử dụng hệ thống theo chức năng

### 1. Khách truy cập

Người chưa đăng nhập có thể truy cập website và xem những nội dung công khai được hệ thống cung cấp.

Để sử dụng các chức năng yêu cầu tài khoản, người dùng cần đăng ký và đăng nhập trước.

### 2. Khách hàng

Tài khoản khách hàng được tạo thông qua biểu mẫu đăng ký trên website.

Sau khi đăng nhập, khách hàng có thể sử dụng các chức năng được cấp quyền, bao gồm:

- Truy cập khu vực dành cho khách hàng.
- Xem thông tin phòng được hệ thống hiển thị.
- Lựa chọn phòng phù hợp.
- Gửi yêu cầu đặt phòng.
- Theo dõi kết quả xử lý yêu cầu theo chức năng hiện có.

Người dùng chỉ được thao tác trên những dữ liệu và chức năng thuộc quyền hạn của tài khoản.

### 3. Quản trị viên

Nếu phiên bản triển khai có cung cấp chức năng quản trị, tài khoản quản trị được sử dụng riêng theo cơ chế phân quyền của hệ thống.

Người dùng thông thường không được tự đăng ký hoặc tự cấp quyền quản trị thông qua biểu mẫu đăng ký khách hàng.

Các chức năng quản trị cần được truy cập bằng tài khoản có thẩm quyền tương ứng.

## Kiểm tra dữ liệu và xác nhận đặt phòng

Sau khi đặt phòng thành công, thông tin tương ứng được lưu trữ trong cơ sở dữ liệu MySQL.

Để kiểm tra, người vận hành có thể mở MySQL Workbench, chọn database của dự án và thực hiện:

```sql
SHOW TABLES;
```

Tiếp theo, xác định bảng `bookings` và xem dữ liệu:

```sql
SELECT * FROM bookings;
```

Trong quá trình thử nghiệm, một lượt đặt phòng được tạo từ thiết bị bên ngoài đã được xác nhận xuất hiện trong bảng này.

Đây là cơ sở để kiểm tra sự liên kết giữa yêu cầu được gửi từ website, quá trình xử lý của Spring Boot và thao tác lưu trữ dữ liệu trong MySQL.

Khi chia sẻ kết quả kiểm tra, không nên công khai thông tin cá nhân của khách hàng, mật khẩu hoặc các dữ liệu xác thực.

## Khi gặp lỗi

Trong quá trình cài đặt và sử dụng, có thể gặp một số vấn đề sau:

- **Không mở được localhost:** Kiểm tra Spring Boot đã khởi động chưa và địa chỉ cổng có chính xác không.
- **Không kết nối được MySQL:** Kiểm tra MySQL Server, tên database, tài khoản, mật khẩu và cấu hình kết nối trong tệp ứng dụng.
- **Maven không tải được thư viện:** Kiểm tra kết nối Internet, cấu hình Maven và thử thực hiện lại lệnh biên dịch.
- **Không đăng ký được tài khoản:** Kiểm tra email, thông tin biểu mẫu và thông báo lỗi do ứng dụng trả về.
- **Không đăng nhập được:** Kiểm tra email và mật khẩu đã đăng ký, đồng thời xem log của Spring Boot nếu cần.
- **Không đặt được phòng:** Kiểm tra thông tin bắt buộc, lựa chọn phòng và phản hồi của hệ thống.
- **Không mở được đường dẫn Cloudflare:** Kiểm tra Spring Boot, MySQL và cửa sổ Terminal đang chạy Cloudflare Tunnel.
- **Đường dẫn demo đã thay đổi:** Quick Tunnel có thể tạo URL mới sau mỗi lần khởi động lại. Cần lấy đường dẫn mới từ Terminal và cập nhật thông tin chia sẻ.

Khi gặp lỗi, nên kiểm tra log của ứng dụng Spring Boot trước, sau đó mới kiểm tra cấu hình database hoặc kết nối mạng.

## Bảo mật và lưu ý khi sử dụng

Hotel Booking System được thử nghiệm với khả năng truy cập từ Internet, do đó cần chú ý bảo vệ thông tin tài khoản và dữ liệu khách hàng.

- Không chia sẻ mật khẩu quản trị hoặc thông tin kết nối MySQL.
- Không đưa các tệp chứa thông tin bí mật lên repository công khai.
- Không sử dụng mật khẩu quan trọng hoặc dữ liệu cá nhân thật trong bản demo.
- Không mở trực tiếp cổng MySQL cho toàn bộ Internet.
- Chỉ sử dụng các chức năng quản trị khi có quyền được cấp.
- Không thực hiện các giao dịch thanh toán thật nếu chưa có hệ thống thanh toán được tích hợp và kiểm thử đầy đủ.

Cloudflare Quick Tunnel được sử dụng cho mục đích thử nghiệm và trình diễn. Phương án này không thay thế cho việc triển khai chính thức trên máy chủ có cấu hình bảo mật, sao lưu và vận hành ổn định.

## Phạm vi và định hướng phát triển

Phiên bản hiện tại tập trung vào việc xây dựng các nghiệp vụ cơ bản của hệ thống đặt phòng khách sạn, bao gồm truy cập website, đăng ký tài khoản bằng email, đăng nhập, đặt phòng và lưu trữ thông tin trong MySQL.

Trong quá trình phát triển tiếp theo, hệ thống có thể được mở rộng theo các hướng:

- Hoàn thiện chức năng quản lý phòng và tình trạng phòng.
- Bổ sung khả năng quản lý và theo dõi đặt phòng.
- Tăng cường kiểm tra tính hợp lệ của thông tin đặt phòng.
- Hoàn thiện phân quyền và bảo vệ tài khoản người dùng.
- Cải thiện giao diện trên điện thoại và các thiết bị có kích thước màn hình khác nhau.
- Bổ sung các chức năng quản trị phù hợp với yêu cầu thực tế.
- Nâng cấp môi trường triển khai để duy trì khả năng truy cập ổn định hơn.

Nếu cần đưa hệ thống vào hoạt động lâu dài, có thể chuyển từ phương án Cloudflare Quick Tunnel sang máy chủ VPS hoặc nền tảng hosting phù hợp, đồng thời cấu hình tên miền, HTTPS, database độc lập và cơ chế sao lưu.

## Kết luận

Hotel Booking System là dự án ứng dụng Java Spring Boot và MySQL để xây dựng một hệ thống đặt phòng khách sạn trên nền tảng web.

Dự án đã được thử nghiệm với khả năng truy cập từ mạng Internet bên ngoài thông qua Cloudflare Quick Tunnel. Người dùng có thể tự đăng ký tài khoản bằng email, đăng nhập và thực hiện nghiệp vụ đặt phòng mà không cần tải mã nguồn hoặc cài đặt môi trường lập trình trên thiết bị của mình.

Thông tin đặt phòng được xác nhận lưu trữ trong cơ sở dữ liệu MySQL, cho thấy hệ thống có thể tiếp nhận và xử lý yêu cầu xuyên suốt từ trình duyệt đến backend và database trong môi trường thử nghiệm.

Dự án là cơ sở để vận dụng các kiến thức về lập trình Java, phát triển ứng dụng web, kết nối cơ sở dữ liệu và triển khai phần mềm, đồng thời có thể tiếp tục được hoàn thiện và mở rộng trong tương lai.
