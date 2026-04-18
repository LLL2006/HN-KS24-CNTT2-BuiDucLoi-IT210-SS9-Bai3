Xác định công cụ: Chọn Cookie

không dùng Session vì Session lưu trữ dữ liệu trên RAM của Server và sẽ bị xóa sạch ngay khi người dùng đóng trình duyệt 

Giải pháp chặn bẫy XSS:
Để ngăn chặn Hacker dùng mã độc JavaScript (document.cookie) để đánh cắp dữ liệu, chúng ta cần sử dụng cờ HttpOnly.