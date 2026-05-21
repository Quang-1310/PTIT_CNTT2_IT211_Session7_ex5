Client
(Gửi request giao dịch)

1. TẦNG CONTROLLER (Cửa ngõ HTTP)
Tiếp nhận DTO đầu vào từ Client.
Chuyển tiếp dữ liệu xuống tầng dưới, không xử lý logic hay bắt lỗi tại đây.
 

2. TẦNG AOP ASPECT (Tấm lưới bảo mật & Bẫy dữ liệu ngầm)
Chặn transaction trước khi vào Service.
Bẫy dữ liệu: Kiểm tra số tiền âm, địa chỉ ví < 5 ký tự -> (Lỗi) Throws InvalidAddressException
Kiểm duyệt rủi ro: Kiểm tra số tiền > 10,000 USD       -> (Lỗi) Throws HighRiskException
Ghi log: Ghi nhận thông tin yêu cầu giao dịch.

Nếu tất cả điều kiện trên đều HỢP LỆ)

3. TẦNG SERVICE (Trái tim nghiệp vụ lõi)
Chỉ thực hiện duy nhất 1 việc: Cập nhật số dư / Lưu lịch sử giao dịch thành công vào Database.
(Nếu có bất kỳ Exception nào bị ném ra ở các bước trên)

4. GLOBAL EXCEPTION HANDLER (@RestControllerAdvice)
Hứng trọn gói các ngoại lệ, đóng gói thành cấu hình JSON chuẩn mã lỗi HTTP 400 Bad Request.