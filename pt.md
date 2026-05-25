# Phân tích cấp độ log

- INFO:
    - Dùng cho các hoạt động diễn ra bình thường, không có lỗi.
    - Trường hợp: Áp dụng mã giảm giá thành công cho người dùng.

- WARN:
    - Dùng cho các lỗi nghiệp vụ hoặc dữ liệu đầu vào không hợp lệ nhưng hệ thống vẫn hoạt động bình thường.
    - Trường hợp: Người dùng nhập mã giảm giá hết hạn hoặc mã không hợp lệ.

- ERROR:
    - Dùng cho các lỗi hệ thống cần được theo dõi và xử lý gấp.
    - Trường hợp: Mất kết nối cơ sở dữ liệu, lỗi logic chương trình, Exception ngoài mong muốn.