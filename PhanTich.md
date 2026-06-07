# Phân tích sự khác biệt giữa Access Token và Refresh Token

## 1) Khác biệt cốt lõi

### Access Token
- Dùng để gọi API hằng ngày.
- Sống ngắn, thường chỉ vài phút đến khoảng 15 phút.
- Mang theo quyền truy cập hiện tại của người dùng, nên thường chứa `roles/authorities`.
- Nếu bị lộ, rủi ro chủ yếu là kẻ xấu có thể gọi API trong thời gian token còn hạn.

### Refresh Token
- Không dùng để gọi API nghiệp vụ trực tiếp.
- Chỉ dùng để xin cấp Access Token mới.
- Sống dài hơn nhiều, thường vài ngày đến vài tuần.
- Nếu bị lộ, kẻ xấu có thể liên tục xin Access Token mới, nên mức độ nguy hiểm cao hơn Access Token.

## 2) Vòng đời

### Access Token
- Được cấp khi đăng nhập.
- Dùng trong thời gian ngắn.
- Hết hạn thì bắt buộc xin token mới.

### Refresh Token
- Được cấp cùng lúc với Access Token.
- Được giữ lâu hơn để tránh phải đăng nhập lại thường xuyên.
- Khi logout, đổi mật khẩu, hoặc phát hiện bất thường thì token này nên bị vô hiệu hóa ngay.

## 3) Cách lưu trữ an toàn phía Client

Cách an toàn nhất thường là:

- Access Token: giữ tạm trong bộ nhớ ứng dụng (memory) hoặc state của client.
- Refresh Token: lưu trong `HttpOnly + Secure + SameSite` cookie.

Lý do:

- `HttpOnly` giúp JavaScript không đọc được cookie, giảm rủi ro XSS.
- `Secure` buộc chỉ gửi qua HTTPS.
- `SameSite` giảm nguy cơ CSRF.

Không nên lưu cả hai token trong `localStorage` nếu có thể, vì:

- XSS có thể đọc được.
- Refresh Token bị lộ thì nguy hiểm hơn rất nhiều.

## 4) Rủi ro khi bị lộ

### Nếu Access Token bị lộ
Kẻ xấu có thể:
- gọi API như người dùng thật
- xem hoặc sửa dữ liệu trong thời gian token còn hạn

Mức độ nguy hiểm:
- ngắn hạn, vì token sẽ hết hạn nhanh
- nếu hệ thống kiểm tra `revoked`, có thể chặn sớm hơn

### Nếu Refresh Token bị lộ
Kẻ xấu có thể:
- xin Access Token mới liên tục
- duy trì truy cập lâu dài, ngay cả khi Access Token cũ đã hết hạn

Mức độ nguy hiểm:
- nghiêm trọng hơn Access Token
- nếu không có cơ chế thu hồi, gần như có thể chiếm quyền lâu dài

## 5) Vai trò của cờ `revoked` trong DB

Thiết kế bảng `Token` với các cờ như:

- `revoked`
- `expired`

giúp hệ thống không chỉ tin vào chữ ký JWT, mà còn kiểm tra trạng thái token ở phía server.

### `expired`
- token đã hết hạn tự nhiên theo thời gian
- dù JWT đúng chữ ký, vẫn bị từ chối

### `revoked`
- token bị thu hồi thủ công hoặc do sự kiện bảo mật
- ví dụ:
  - logout
  - đổi mật khẩu
  - đăng nhập từ thiết bị mới
  - phát hiện token bị rò rỉ

## 6) Cơ chế phòng ngự mà thiết kế này mang lại

### Khi logout
- hệ thống cập nhật token trong DB:
  - `revoked = true`
  - `expired = true`
- từ đó, token cũ không dùng lại được nữa

### Khi token bị lộ
- dù JWT còn đúng chữ ký, filter vẫn kiểm tra DB
- nếu thấy `revoked = true` thì trả `401 Unauthorized`

### Khi cần cưỡng chế đăng xuất
- chỉ cần đánh dấu token/session tương ứng là revoked
- người dùng không thể tiếp tục dùng token đó

## 7) Ý nghĩa thực tế

Cơ chế `revoked` biến JWT từ kiểu “stateless hoàn toàn” sang mô hình **stateless về xác thực chữ ký, nhưng có kiểm soát trạng thái ở server**.

Điều này rất hữu ích vì:
- JWT tự thân không thể bị “xóa” khỏi client sau khi phát hành
- nhưng DB `revoked` cho phép server chủ động vô hiệu hóa token đã phát hành

## 8) Kết luận ngắn

- Access Token: ngắn hạn, dùng để gọi API.
- Refresh Token: dài hạn, dùng để xin Access Token mới.
- Refresh Token bị lộ nguy hiểm hơn.
- Lưu an toàn nhất: Access Token trong memory, Refresh Token trong HttpOnly Secure cookie.
- Cờ `revoked` trong DB giúp hệ thống thu hồi token ngay lập tức, xử lý logout, và giảm thiệt hại khi token bị lộ.