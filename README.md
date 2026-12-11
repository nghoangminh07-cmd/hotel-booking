# HOTEL BOOKING SYSTEM
## Hệ thống đặt phòng khách sạn trực tuyến

### Giới thiệu

Hotel Booking System là dự án xây dựng hệ thống hỗ trợ quản lý và đặt phòng khách sạn thông qua nền tảng web. Hệ thống hướng đến việc cung cấp một môi trường thuận tiện để khách hàng tìm hiểu thông tin phòng, đăng ký tài khoản, đăng nhập và thực hiện các thao tác đặt phòng trực tuyến.

Dự án được phát triển bằng Java, sử dụng Spring Boot làm nền tảng xử lý phía máy chủ và MySQL làm hệ quản trị cơ sở dữ liệu.

Hệ thống được xây dựng theo hướng cho phép người dùng truy cập thông qua trình duyệt web mà không cần cài đặt môi trường lập trình trên thiết bị sử dụng. Người dùng có thể tự đăng ký tài khoản bằng email và sử dụng các chức năng dành cho khách hàng sau khi đăng nhập.

Bên cạnh việc vận hành trong môi trường cục bộ, dự án đã được triển khai thử nghiệm truy cập công khai thông qua ngrok, cho phép người dùng truy cập website từ các thiết bị và mạng Internet khác nhau.

---

## 1. LIVE DEMO – TRUY CẬP WEBSITE

### 1.1. Đường dẫn truy cập

**[TRUY CẬP HOTEL BOOKING SYSTEM](https://exploring-repeated-moving.ngrok-free.dev/login)**

Đây là đường dẫn đến trang đăng nhập của hệ thống.

Người dùng chỉ cần:
- Một thiết bị có kết nối Internet.
- Một trình duyệt web như Google Chrome, Microsoft Edge hoặc Mozilla Firefox.
- Một địa chỉ email để đăng ký tài khoản mới.

**Không cần tài khoản GitHub, không cần tải mã nguồn, không cần cài đặt Java, Maven hoặc MySQL.**

### 1.2. Lưu ý khi truy cập

Website được công khai thông qua ngrok, sử dụng máy tính của người vận hành làm máy chủ thử nghiệm.

Đường dẫn ngrok được cấp theo tài khoản và có thể sử dụng lại qua nhiều lần khởi động Tunnel.

Tuy nhiên, website chỉ có thể truy cập khi:
- Máy tính lưu trữ ứng dụng đang hoạt động và có kết nối Internet.
- MySQL Server đang chạy.
- Ứng dụng Spring Boot đang hoạt động.
- Ngrok đang duy trì kết nối.

Khi người vận hành dừng ngrok hoặc tắt máy tính, website sẽ tạm thời không truy cập được.

Nếu ngrok hiển thị trang xác nhận truy cập, người dùng chọn Visit để tiếp tục vào website.

---

## 2. HƯỚNG DẪN SỬ DỤNG

### 2.1. Đăng ký tài khoản

Hotel Booking System cho phép người dùng tự đăng ký tài khoản mà không cần quản trị viên cấp tài khoản trước.

Các bước thực hiện:

1. Truy cập đường dẫn website tại mục Live Demo.
2. Tại trang đăng nhập, chọn chức năng Register hoặc Sign Up.
3. Nhập địa chỉ email theo yêu cầu của biểu mẫu.
4. Nhập mật khẩu và các thông tin cần thiết khác.
5. Kiểm tra lại thông tin đã nhập.
6. Gửi biểu mẫu đăng ký và chờ hệ thống xử lý.
7. Sau khi đăng ký thành công, người dùng có thể sử dụng tài khoản vừa tạo.

Email được sử dụng làm thông tin định danh tài khoản. Tài khoản đăng ký mới được sử dụng với quyền khách hàng, không mặc nhiên có quyền quản trị.

### 2.2. Đăng nhập

Sau khi đăng ký thành công:

1. Mở trang Login.
2. Nhập email đã đăng ký.
3. Nhập mật khẩu tương ứng.
4. Chọn nút Login.
5. Chờ hệ thống xác thực và chuyển đến giao diện tương ứng.

Người dùng cần sử dụng đúng email và mật khẩu đã đăng ký.

### 2.3. Xem thông tin phòng

Sau khi đăng nhập, khách hàng có thể truy cập khu vực hiển thị danh sách phòng.

Các thông tin được cung cấp trên giao diện có thể bao gồm mã phòng, loại phòng, giá phòng và tình trạng phòng.

Khách hàng căn cứ vào những thông tin này để lựa chọn phòng phù hợp với nhu cầu lưu trú.

### 2.4. Đặt phòng

Đây là một trong những nghiệp vụ chính của hệ thống.

Quy trình thực hiện:

1. Đăng nhập bằng tài khoản khách hàng.
2. Mở danh sách phòng.
3. Lựa chọn phòng cần đặt.
4. Nhập các thông tin đặt phòng theo biểu mẫu, bao gồm thời gian lưu trú và những thông tin bắt buộc khác.
5. Kiểm tra lại thông tin.
6. Gửi yêu cầu đặt phòng.
7. Chờ hệ thống xử lý và hiển thị kết quả.

Khi yêu cầu được ghi nhận thành công, thông tin đặt phòng được lưu trữ trong cơ sở dữ liệu MySQL, tại bảng `bookings`.

---

## 3. TRẠNG THÁI ĐẶT PHÒNG VÀ THANH TOÁN

### 3.1. Booking Status

Sau khi khách hàng gửi yêu cầu đặt phòng, hệ thống ghi nhận trạng thái ban đầu là `Pending`.

Trạng thái này biểu thị yêu cầu đang chờ quản trị viên tiếp nhận và xử lý.

`Pending` là một trạng thái hợp lệ trong quy trình nghiệp vụ của dự án, không đồng nghĩa với việc đặt phòng thất bại.

### 3.2. Payment Status

Thông tin thanh toán cũng có thể được ghi nhận với trạng thái `Pending` trong quá trình chờ xử lý.

Hotel Booking System sử dụng cơ chế mô phỏng nghiệp vụ thanh toán trong phạm vi dự án. Hệ thống không được giới thiệu như một cổng thanh toán trực tuyến thực tế và không thực hiện giao dịch thu tiền thật.

### 3.3. Vai trò của Admin

Quản trị viên có vai trò tiếp nhận và xử lý các yêu cầu đặt phòng.

Sau khi đăng nhập bằng tài khoản quản trị, Admin có thể kiểm tra và chấp nhận yêu cầu theo chức năng được xây dựng trong hệ thống.

Vì vậy, việc Booking Status và Payment Status hiển thị `Pending` ngay sau khi khách hàng gửi yêu cầu là phù hợp với quy trình mô phỏng hiện tại.

Các thao tác xử lý tiếp theo được thực hiện thông qua tài khoản quản trị, không phải bằng quyền của khách hàng thông thường.

---

## 4. KHỞI ĐỘNG NHANH VÀ VẬN HÀNH HỆ THỐNG

Phần này dành cho người quản trị hoặc người vận hành dự án, nhằm giúp khởi động website bất cứ khi nào cần trình diễn hoặc cung cấp quyền truy cập cho người dùng.

### 4.1. Chuẩn bị

Trước khi khởi động, cần bảo đảm:
- Máy tính có kết nối Internet.
- MySQL Server đã được cài đặt và cấu hình.
- Mã nguồn Hotel Booking System có sẵn trên máy tính.
- Java và các thư viện cần thiết đã được thiết lập.
- Ngrok đã được cài đặt và cấu hình Authtoken.

### 4.2. Khởi động MySQL

Mở Windows Services hoặc công cụ quản lý MySQL và bảo đảm MySQL Server đang hoạt động.

Cơ sở dữ liệu của dự án cần sẵn sàng để Spring Boot có thể kết nối.

### 4.3. Khởi động Spring Boot

Mở dự án Hotel Booking System bằng VS Code hoặc IDE đang sử dụng.

Chạy ứng dụng bằng cấu hình Run hiện có hoặc Maven Wrapper nếu dự án sử dụng Maven:

```powershell
.\mvnw.cmd spring-boot:run
```

Chờ đến khi ứng dụng khởi động thành công.

Kiểm tra ứng dụng bằng trình duyệt:

```text
http://localhost:8080
```

Nếu trang web hiển thị bình thường, có thể chuyển sang bước tiếp theo.

### 4.4. Khởi động ngrok

Mở một cửa sổ PowerShell mới và chạy:

```powershell
ngrok http 8080
```

Chờ ngrok kết nối thành công và hiển thị trạng thái Forwarding.

Đường dẫn HTTPS được cấp theo tài khoản ngrok sẽ được sử dụng làm địa chỉ truy cập công khai của Hotel Booking System.

### 4.5. Kiểm tra và đăng nhập quản trị

Sau khi ngrok hoạt động:

1. Mở URL ngrok đã được cấp.
2. Kiểm tra trang đăng nhập.
3. Đăng nhập bằng tài khoản Admin đã được cấp.
4. Kiểm tra các chức năng quản trị.
5. Tiếp nhận và xử lý các yêu cầu đặt phòng đang chờ theo nghiệp vụ của hệ thống.

Không sử dụng chức năng đăng ký tài khoản khách hàng để tạo quyền quản trị.

### 4.6. Dừng hệ thống

Khi kết thúc buổi trình diễn hoặc không cần cung cấp quyền truy cập:

1. Mở PowerShell đang chạy ngrok và nhấn `Ctrl + C`.
2. Dừng ứng dụng Spring Boot trong VS Code hoặc IDE.
3. Dừng MySQL Server nếu không còn nhu cầu sử dụng.

Tên miền ngrok vẫn được giữ lại để sử dụng trong các lần khởi động tiếp theo.

**Lưu ý:** Khi cần mở lại website, không phải cấu hình lại Authtoken hoặc tạo tên miền mới. Chỉ cần khởi động các thành phần theo đúng thứ tự.

---

## 5. CÔNG NGHỆ VÀ KIẾN TRÚC HỆ THỐNG

### 5.1. Công nghệ sử dụng

Các công nghệ chính được sử dụng trong dự án:

- **Java:** Ngôn ngữ lập trình chính, sử dụng để xây dựng ứng dụng phía máy chủ.
- **Spring Boot:** Nền tảng phát triển ứng dụng Java, hỗ trợ tổ chức chương trình và xử lý nghiệp vụ.
- **MySQL:** Hệ quản trị cơ sở dữ liệu quan hệ, lưu trữ thông tin người dùng và đặt phòng.
- **Apache Maven:** Công cụ quản lý dự án và các thư viện phụ thuộc.
- **ngrok:** Công cụ tạo đường dẫn truy cập công khai đến ứng dụng đang chạy trong môi trường nội bộ.

### 5.2. Mô hình hoạt động

Hệ thống vận hành theo luồng kết nối:

**Internet → ngrok → Java Spring Boot → MySQL**

Trong đó:

- Người dùng gửi yêu cầu từ trình duyệt.
- ngrok chuyển tiếp yêu cầu đến ứng dụng đang chạy trên máy tính.
- Spring Boot tiếp nhận và xử lý nghiệp vụ.
- MySQL lưu trữ hoặc cung cấp dữ liệu theo yêu cầu.

Bản demo hiện tại sử dụng một máy tính cá nhân để chạy ứng dụng và cơ sở dữ liệu, không phải hệ thống máy chủ độc lập.

---

## 6. KIỂM THỬ VÀ PHẠM VI DỰ ÁN

### 6.1. Các nội dung đã kiểm thử

Trong quá trình triển khai thử nghiệm truy cập công khai, các thao tác sau đã được thực hiện thành công:

1. Khởi động Spring Boot và kết nối MySQL.
2. Tạo đường dẫn truy cập công khai bằng ngrok.
3. Truy cập trang đăng nhập bằng điện thoại sử dụng mạng 4G/5G.
4. Đăng ký tài khoản mới bằng email.
5. Đăng nhập bằng tài khoản vừa tạo.
6. Thực hiện đặt phòng từ thiết bị bên ngoài mạng nội bộ.
7. Kiểm tra MySQL và xác nhận thông tin đặt phòng được lưu trong bảng `bookings`.

Kết quả cho thấy hệ thống có thể tiếp nhận yêu cầu từ người dùng bên ngoài mạng nội bộ, xử lý nghiệp vụ đặt phòng và lưu trữ dữ liệu trong cơ sở dữ liệu.

### 6.2. Phạm vi hiện tại

Phiên bản hiện tại tập trung vào các nghiệp vụ cơ bản:

- Truy cập website công khai.
- Đăng ký tài khoản khách hàng bằng email.
- Đăng nhập.
- Xem thông tin phòng.
- Gửi yêu cầu đặt phòng.
- Ghi nhận trạng thái đặt phòng và thanh toán.
- Quản trị viên tiếp nhận và xử lý yêu cầu theo quyền được cấp.

Thanh toán được mô phỏng trong phạm vi dự án, không tích hợp cổng thanh toán thu tiền thật.

### 6.3. Bảo mật và sử dụng bản demo

Do website được công khai tạm thời để phục vụ thử nghiệm:

- Nên sử dụng email và dữ liệu thử nghiệm.
- Không nhập thông tin cá nhân nhạy cảm hoặc thông tin thanh toán thật.
- Không chia sẻ tài khoản quản trị.
- Không công khai Authtoken ngrok hoặc thông tin kết nối MySQL.
- Không mở trực tiếp cổng MySQL cho toàn bộ Internet.

Ngrok chỉ đảm nhiệm việc tạo kết nối công khai đến ứng dụng, không thay thế cơ chế bảo mật và phân quyền của hệ thống.

Nếu muốn đưa website vào hoạt động lâu dài, cần triển khai trên máy chủ Internet phù hợp, bổ sung tên miền, cấu hình bảo mật, sao lưu và vận hành cơ sở dữ liệu độc lập.

---

## 7. KẾT LUẬN VÀ ĐỊNH HƯỚNG PHÁT TRIỂN

Hotel Booking System là dự án ứng dụng Java Spring Boot và MySQL trong việc xây dựng một hệ thống đặt phòng khách sạn trên nền tảng web.

Thông qua quá trình phát triển và thử nghiệm, hệ thống đã thể hiện khả năng tiếp nhận người dùng từ Internet, hỗ trợ đăng ký tài khoản bằng email, đăng nhập, thực hiện đặt phòng và lưu trữ thông tin vào cơ sở dữ liệu.

Việc sử dụng ngrok cho phép công khai ứng dụng trong môi trường thử nghiệm mà không yêu cầu người truy cập tải mã nguồn hoặc cài đặt môi trường lập trình trên thiết bị. Tên miền dev được cấp theo tài khoản cũng giúp duy trì cùng một địa chỉ truy cập qua nhiều lần khởi động Tunnel.

Trong tương lai, hệ thống có thể tiếp tục được hoàn thiện thông qua việc mở rộng các chức năng quản lý phòng, quản lý đặt phòng, nâng cao bảo mật, cải thiện giao diện và nghiên cứu triển khai trên máy chủ độc lập.

Dự án là cơ hội vận dụng kiến thức về lập trình Java, phát triển ứng dụng web, quản lý cơ sở dữ liệu và triển khai phần mềm, đồng thời tạo nền tảng cho việc mở rộng hệ thống trong những giai đoạn tiếp theo.
