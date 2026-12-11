# HOTEL BOOKING SYSTEM
## Hệ thống đặt phòng khách sạn trực tuyến

## 1. Giới thiệu dự án

Hotel Booking System là dự án xây dựng hệ thống hỗ trợ quản lý và đặt phòng khách sạn thông qua nền tảng web. Hệ thống hướng đến việc cung cấp một môi trường thuận tiện để khách hàng tìm hiểu thông tin phòng, đăng ký tài khoản, đăng nhập và thực hiện các thao tác đặt phòng trực tuyến.

Dự án được phát triển bằng ngôn ngữ Java, sử dụng Spring Boot làm nền tảng xử lý phía máy chủ và MySQL làm hệ quản trị cơ sở dữ liệu. Các thành phần được tổ chức nhằm hỗ trợ tiếp nhận yêu cầu từ người dùng, xử lý nghiệp vụ và lưu trữ thông tin trong cơ sở dữ liệu.

Hotel Booking System được xây dựng với định hướng cho phép người dùng tiếp cận thông qua trình duyệt web, không yêu cầu cài đặt môi trường lập trình trên thiết bị sử dụng. Người dùng có thể tự đăng ký tài khoản bằng email và sử dụng các chức năng dành cho khách hàng sau khi đăng nhập.

Bên cạnh việc chạy trong môi trường cục bộ, dự án đã được triển khai thử nghiệm để truy cập từ Internet thông qua Cloudflare Quick Tunnel. Quá trình thử nghiệm đã xác nhận khả năng truy cập website từ thiết bị bên ngoài, đăng ký tài khoản mới, đăng nhập và thực hiện đặt phòng. Thông tin đặt phòng tương ứng cũng được xác nhận lưu trữ trong bảng `bookings` của cơ sở dữ liệu MySQL.

## 2. Truy cập website – Live Demo

### 2.1. Đường dẫn truy cập

Người dùng có thể trải nghiệm Hotel Booking System trực tiếp thông qua đường dẫn:

**[TRUY CẬP HOTEL BOOKING SYSTEM](https://openings-constant-route-valuation.trycloudflare.com/login)**

Đây là đường dẫn đến trang đăng nhập của hệ thống.

Để sử dụng website, bạn chỉ cần:
- Một thiết bị có kết nối Internet.
- Một trình duyệt web như Google Chrome, Microsoft Edge hoặc Mozilla Firefox.
- Một địa chỉ email để đăng ký tài khoản mới.

**Không cần có tài khoản GitHub, tải mã nguồn, cài đặt Java, Maven hoặc MySQL.** Người dùng có thể truy cập và trải nghiệm hệ thống trực tiếp thông qua trình duyệt.

### 2.2. Lưu ý về bản demo

Website hiện được công khai thông qua Cloudflare Quick Tunnel, sử dụng máy tính chạy ứng dụng làm máy chủ thử nghiệm.

Do đó, đường dẫn có một số giới hạn:
- Website chỉ hoạt động khi máy tính lưu trữ ứng dụng được bật và có kết nối Internet.
- Ứng dụng Spring Boot, cơ sở dữ liệu MySQL và Cloudflare Tunnel phải tiếp tục hoạt động.
- Khi Tunnel bị dừng, người dùng bên ngoài sẽ không thể truy cập website.
- Khi tạo Tunnel mới, địa chỉ truy cập có thể thay đổi.
- Đây là phiên bản demo phục vụ mục đích học tập và trình diễn, chưa phải hệ thống hosting chính thức hoạt động liên tục.

Nếu đường dẫn tạm thời không truy cập được, có thể hệ thống đang ngừng hoạt động hoặc địa chỉ Tunnel đã được thay đổi.

## 3. Hướng dẫn sử dụng

### 3.1. Đăng ký tài khoản mới

Hotel Booking System cho phép người dùng tự đăng ký tài khoản mà không cần quản trị viên cấp tài khoản trước.

Đối với người chưa có tài khoản, thực hiện các bước sau:

1. Truy cập đường dẫn website tại mục Live Demo.
2. Tại trang đăng nhập, tìm chức năng Register hoặc Sign Up.
3. Nhập địa chỉ email theo yêu cầu của biểu mẫu.
4. Nhập mật khẩu và các thông tin cần thiết khác.
5. Kiểm tra lại thông tin đã nhập.
6. Gửi biểu mẫu đăng ký và chờ hệ thống xử lý.
7. Sau khi đăng ký thành công, người dùng có thể sử dụng tài khoản vừa tạo để đăng nhập.

Địa chỉ email được sử dụng làm thông tin định danh tài khoản. Người dùng cần sử dụng email phù hợp và ghi nhớ mật khẩu đã đăng ký.

Tài khoản được tạo thông qua chức năng đăng ký công khai dành cho khách hàng, không mặc nhiên có quyền quản trị hệ thống.

### 3.2. Đăng nhập

Sau khi có tài khoản, người dùng có thể đăng nhập vào hệ thống bằng email và mật khẩu.

Các bước thực hiện:

1. Mở trang Login.
2. Nhập địa chỉ email đã đăng ký.
3. Nhập mật khẩu tương ứng.
4. Chọn nút Login.
5. Chờ hệ thống xác thực thông tin.
6. Sau khi đăng nhập thành công, người dùng được chuyển đến giao diện tương ứng với tài khoản.

Nếu không đăng nhập được, hãy kiểm tra lại email, mật khẩu và thông báo phản hồi của hệ thống.

### 3.3. Xem thông tin phòng

Sau khi đăng nhập, khách hàng có thể truy cập khu vực hiển thị thông tin phòng theo các chức năng được cung cấp.

Người dùng có thể tìm hiểu những thông tin như mã phòng, loại phòng, giá phòng và tình trạng phòng nếu được hiển thị trên giao diện.

Thông tin này là cơ sở để khách hàng lựa chọn phòng phù hợp trước khi gửi yêu cầu đặt phòng.

### 3.4. Đặt phòng

Đặt phòng là một trong những nghiệp vụ chính của Hotel Booking System.

Quy trình thực hiện:

1. Đăng nhập bằng tài khoản khách hàng.
2. Mở danh sách phòng.
3. Lựa chọn phòng cần đặt.
4. Nhập các thông tin đặt phòng theo biểu mẫu, bao gồm thời gian lưu trú và những thông tin bắt buộc khác.
5. Kiểm tra lại thông tin đã nhập.
6. Gửi yêu cầu đặt phòng.
7. Chờ hệ thống tiếp nhận và hiển thị kết quả.

Khi yêu cầu được ghi nhận thành công, thông tin đặt phòng sẽ được lưu trữ trong cơ sở dữ liệu MySQL, tại bảng `bookings`.

Người dùng có thể kiểm tra thông tin và trạng thái đặt phòng trên giao diện theo chức năng hiện có.

## 4. Trạng thái đặt phòng và thanh toán

### 4.1. Trạng thái đặt phòng (Booking Status)

Sau khi khách hàng gửi yêu cầu đặt phòng, hệ thống ghi nhận trạng thái ban đầu của yêu cầu.

Trong phiên bản hiện tại, trạng thái `Pending` được sử dụng để biểu thị yêu cầu đang chờ quản trị viên tiếp nhận và xử lý.

Điều này không đồng nghĩa với việc thao tác đặt phòng bị lỗi hoặc thất bại. Đây là trạng thái nằm trong quy trình xử lý của hệ thống.

### 4.2. Trạng thái thanh toán (Payment Status)

Tương tự, thông tin thanh toán có thể được ghi nhận với trạng thái `Pending` trong quá trình chờ xử lý.

Hotel Booking System sử dụng cơ chế mô phỏng nghiệp vụ thanh toán trong phạm vi dự án. Hệ thống không được giới thiệu như một cổng thanh toán trực tuyến thực tế và không thực hiện giao dịch thu tiền thật.

### 4.3. Vai trò của quản trị viên (Administrator)

Quy trình xử lý đặt phòng có sự tham gia của quản trị viên.

Sau khi đăng nhập bằng tài khoản có quyền quản trị, Admin có thể tiếp nhận và xử lý các yêu cầu đặt phòng theo chức năng được xây dựng trong hệ thống.

Vì vậy, khi khách hàng vừa gửi yêu cầu, việc Booking Status và Payment Status hiển thị `Pending` là trạng thái có thể chấp nhận được trong quy trình mô phỏng hiện tại.

Các thao tác xử lý tiếp theo được thực hiện thông qua tài khoản quản trị, không phải thông qua quyền của khách hàng thông thường.

**Lưu ý:** Các trạng thái trên phản ánh quy trình mô phỏng của dự án, không phải xác nhận rằng một giao dịch tài chính ngoài đời thực đã được thực hiện.

## 5. Các chức năng chính

Hotel Booking System tập trung vào những nghiệp vụ cơ bản sau:

| Chức năng | Mô tả |
|---|---|
| Truy cập website | Cho phép người dùng truy cập thông qua trình duyệt web. |
| Đăng ký tài khoản | Người dùng tự tạo tài khoản bằng email. |
| Đăng nhập | Xác thực tài khoản bằng email và mật khẩu. |
| Xem thông tin phòng | Hiển thị thông tin phòng theo chức năng hệ thống. |
| Đặt phòng | Tiếp nhận và ghi nhận yêu cầu đặt phòng. |
| Quản lý trạng thái | Theo dõi trạng thái đặt phòng và thanh toán. |
| Quản trị | Hỗ trợ quản trị viên tiếp nhận và xử lý yêu cầu theo quyền được cấp. |
| Lưu trữ dữ liệu | Ghi nhận thông tin người dùng và đặt phòng trong MySQL. |

Các chức năng trên được tổ chức nhằm mô phỏng quy trình hoạt động cơ bản của một hệ thống đặt phòng khách sạn trực tuyến.

## 6. Công nghệ sử dụng

Dự án sử dụng các công nghệ chính:

**Java**

Ngôn ngữ lập trình được sử dụng để xây dựng các thành phần xử lý phía máy chủ và nghiệp vụ của hệ thống.

**Spring Boot**

Nền tảng phát triển ứng dụng Java, hỗ trợ tổ chức chương trình, tiếp nhận yêu cầu và xử lý các nghiệp vụ liên quan đến người dùng và đặt phòng.

**MySQL**

Hệ quản trị cơ sở dữ liệu quan hệ, đảm nhiệm việc lưu trữ và quản lý thông tin của hệ thống. Bảng `bookings` được sử dụng để lưu trữ thông tin đặt phòng.

**Cloudflare Tunnel**

Công cụ hỗ trợ tạo đường dẫn truy cập công khai đến ứng dụng đang chạy trong môi trường nội bộ. Trong dự án này, Cloudflare Quick Tunnel được sử dụng để thử nghiệm khả năng truy cập website từ Internet bên ngoài.

## 7. Quá trình triển khai và kiểm thử

Bên cạnh việc phát triển ứng dụng trong môi trường cục bộ, Hotel Booking System đã được đưa vào thử nghiệm truy cập công khai thông qua Cloudflare Quick Tunnel.

Quá trình triển khai thử nghiệm được thực hiện theo mô hình:

**Internet → Cloudflare Tunnel → Java Spring Boot → MySQL**

Trong đó, Cloudflare Tunnel đóng vai trò tạo đường kết nối từ Internet đến ứng dụng đang chạy trên máy tính cá nhân. Spring Boot tiếp nhận và xử lý yêu cầu, sau đó tương tác với MySQL để lưu trữ hoặc truy xuất dữ liệu.

Các nội dung đã được kiểm thử thành công gồm:

1. Khởi động ứng dụng Spring Boot và kết nối với MySQL.
2. Tạo đường dẫn truy cập công khai thông qua Cloudflare Tunnel.
3. Truy cập trang đăng nhập bằng điện thoại sử dụng mạng di động 4G/5G.
4. Đăng ký tài khoản khách hàng mới bằng email.
5. Đăng nhập bằng tài khoản vừa tạo.
6. Thực hiện đặt phòng từ thiết bị bên ngoài mạng nội bộ.
7. Kiểm tra cơ sở dữ liệu MySQL và xác nhận bản ghi tương ứng xuất hiện trong bảng `bookings`.

Kết quả cho thấy hệ thống có thể tiếp nhận yêu cầu từ người dùng bên ngoài mạng nội bộ, xử lý nghiệp vụ đặt phòng và lưu trữ dữ liệu trong môi trường thử nghiệm.

Các chức năng mô phỏng và xử lý bằng tài khoản quản trị có thể được trình diễn bổ sung khi cần đánh giá quy trình quản lý của hệ thống.

## 8. Lưu ý về bảo mật và sử dụng bản demo

Do website được công khai tạm thời để phục vụ trình diễn, người sử dụng cần lưu ý:

- Nên sử dụng email và mật khẩu thử nghiệm.
- Không nhập thông tin cá nhân nhạy cảm hoặc thông tin thanh toán thật.
- Không chia sẻ thông tin tài khoản quản trị.
- Không thực hiện giao dịch tài chính thật thông qua bản demo.
- Không sử dụng bản demo làm dịch vụ đặt phòng thương mại hoặc hệ thống giao dịch chính thức.

Đối với người vận hành, cần bảo vệ thông tin kết nối MySQL, tài khoản quản trị và các dữ liệu nhạy cảm. Cơ sở dữ liệu không được mở trực tiếp cho toàn bộ Internet.

Cloudflare Quick Tunnel chỉ phục vụ mục đích thử nghiệm và trình diễn. Nếu muốn hệ thống hoạt động liên tục trong tương lai, cần triển khai trên máy chủ Internet phù hợp, bổ sung cấu hình tên miền, HTTPS, sao lưu và các biện pháp bảo mật cần thiết.

## 9. Phạm vi và định hướng phát triển

Phiên bản hiện tại tập trung vào việc xây dựng và kiểm tra các nghiệp vụ cơ bản của một hệ thống đặt phòng khách sạn, bao gồm truy cập website, đăng ký tài khoản, đăng nhập, xem thông tin phòng, đặt phòng và mô phỏng trạng thái xử lý đặt phòng, thanh toán.

Trong tương lai, hệ thống có thể tiếp tục được hoàn thiện theo các hướng:

- Mở rộng chức năng quản lý phòng và tình trạng phòng.
- Hoàn thiện quản lý thông tin khách hàng và đặt phòng.
- Tăng cường kiểm tra tính hợp lệ của các yêu cầu đặt phòng.
- Bổ sung khả năng theo dõi và quản lý trạng thái chi tiết hơn.
- Hoàn thiện giao diện trên các thiết bị di động.
- Cải thiện cơ chế bảo mật và phân quyền.
- Nghiên cứu triển khai trên máy chủ độc lập để duy trì khả năng truy cập ổn định hơn.
- Xem xét tích hợp cổng thanh toán thực tế nếu phạm vi phát triển trong tương lai yêu cầu.

Các định hướng trên là những khả năng mở rộng, không phải tất cả đều đã được triển khai trong phiên bản hiện tại.

## 10. Kết luận

Hotel Booking System là dự án ứng dụng Java Spring Boot và MySQL trong việc xây dựng một hệ thống đặt phòng khách sạn trên nền tảng web.

Thông qua quá trình phát triển và thử nghiệm, hệ thống đã thể hiện khả năng tiếp nhận người dùng từ Internet, hỗ trợ đăng ký tài khoản bằng email, đăng nhập, thực hiện đặt phòng và lưu trữ thông tin vào cơ sở dữ liệu.

Việc sử dụng Cloudflare Quick Tunnel cho phép công khai ứng dụng trong môi trường thử nghiệm mà không yêu cầu người truy cập tải mã nguồn hoặc cài đặt môi trường lập trình. Đây cũng là cơ sở để kiểm tra khả năng hoạt động của hệ thống trên các thiết bị và mạng Internet khác nhau.

Dự án là cơ hội vận dụng kiến thức về lập trình Java, xây dựng ứng dụng web, quản lý cơ sở dữ liệu và triển khai phần mềm, đồng thời tạo nền tảng cho việc hoàn thiện và mở rộng hệ thống trong tương lai.
