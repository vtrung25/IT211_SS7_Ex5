[ Tầng AOP Aspect ] (Ném lỗi: HighRiskException / InvalidAddressException / ...)
│
│ (Luồng chạy bị ngắt ngay lập tức - Không chạm tới Tầng Service)
▼
[ 4. Tầng Global Exception Handler ] (GlobalExceptionHandler)
│
├─► Hút toàn bộ ngoại lệ được cấu hình về một mối tập trung.
├─► Trích xuất thông tin lỗi, lớp ngoại lệ và thời gian xảy ra lỗi.
├─► Đóng gói toàn bộ cấu trúc thành một đối tượng Map (Cấu trúc JSON).
▼
[ Client / Postman ] ──► Nhận HTTP 400 Bad Request kèm cục dữ liệu JSON chuẩn mực.