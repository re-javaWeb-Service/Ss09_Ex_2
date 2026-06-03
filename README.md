### Phân tích cấp độ Log (Log Levels)

Dựa theo bối cảnh và quy tắc nghiệp vụ của hệ thống, chúng ta cần phân loại log thành 3 cấp độ như sau:

1. **INFO (Thông tin):** Ghi nhận các sự kiện hệ thống hoạt động bình thường, luồng nghiệp vụ chạy thành công.
   -> *Áp dụng:* Khi người dùng nhập đúng mã và áp dụng thành công.
2. **WARN (Cảnh báo):** Ghi nhận các lỗi phát sinh do ngoại cảnh hoặc do người dùng (client error) như nhập sai định dạng, dữ liệu hết hạn. Hệ thống vẫn chạy bình thường và dev không cần can thiệp.
   -> *Áp dụng:* Khi người dùng nhập sai mã hoặc mã "EXPIRED".
3. **ERROR (Lỗi nghiêm trọng):** Ghi nhận các lỗi xuất phát từ phía server (sập Database, NullPointerException, lỗi logic). Đây là các lỗi cần được highlight đỏ trên hệ thống monitor để dev vào xử lý ngay lập tức.
   -> *Áp dụng:* Khi mất kết nối DB."# Ss09_Ex_2" 
