## Giải pháp 1: Dùng thẻ <input type="hidden"> của HTML/Thymeleaf
### Dữ liệu được đẩy qua lại giữa Client ↔ Server qua mỗi lần submit form.

- Bước 1: Người dùng nhập → submit → Server nhận dữ liệu, render trang Bước 2 kèm tất cả dữ liệu Bước 1 dưới dạng các <input type="hidden">.
- Bước 2: Submit → Server nhận lại toàn bộ hidden từ Bước 1 + dữ liệu mới Bước 2 → render Bước 3 với tất cả hidden.
- Bước 3: Submit toàn bộ dữ liệu (hidden + Bước 3) → lưu DB 1 lần.
- Dữ liệu “sống sót” nhờ việc browser gửi lại hết mỗi request.

## Giải pháp 2: Dùng @SessionAttributes gắn trên Controller của Spring
### Dữ liệu được giữ hoàn toàn ở Server trong HttpSession.

- Controller được annotate @SessionAttributes("sellerForm").
- Mỗi @ModelAttribute("sellerForm") sẽ tự động lấy/đặt object từ Session.
- Người dùng chỉ submit dữ liệu của bước hiện tại, Spring tự động merge vào object đang nằm trong Session.
- Đến Bước 3 mới lưu DB 1 lần duy nhất.

## So sánh & Lựa chọn
| Tiêu chí | Giải pháp 1 (Hidden Input) | Giải pháp 2 (@SessionAttributes) | Người thắng |
|----------|-----------------------------|----------------------------------|-------------|
| Bảo mật | Thấp – Khách mở F12 → dễ sửa hoặc inject dữ liệu | Cao – Dữ liệu nằm hoàn toàn ở Server, khách không thể sửa trực tiếp | Giải pháp 2 |
| Độ phức tạp khi code | Cao – Phải copy-paste hàng chục hidden field ở mọi bước (50 fields → cực kỳ dễ sót) | Thấp – Code sạch, mỗi bước chỉ cần bind field của mình | Giải pháp 2 |
| Rủi ro phình bộ nhớ Server | Thấp – Dữ liệu nằm ở Client, bỏ ngang không tốn RAM server | Cao nếu quên dọn dẹp (hàng ngàn người bỏ giữa chừng → session đầy) | Giải pháp 1 (nhưng có cách khắc phục) |