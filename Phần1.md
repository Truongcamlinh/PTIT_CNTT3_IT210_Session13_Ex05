Phân tích lỗi 

Lỗi: LazyInitializationException

Nguyên nhân:
Quan hệ @OneToMany(fetch = LAZY) chỉ load dữ liệu khi truy cập. Nếu truy cập prescription.getDetails() sau khi Session đã đóng → Hibernate không thể load → lỗi.

Ví dụ lỗi:

Controller lấy danh sách đơn thuốc
View (Thymeleaf) gọi prescription.details
Session đã đóng → crash
Cách khắc phục
Dùng JOIN FETCH trong HQL
FROM Prescription p LEFT JOIN FETCH p.details
Hoặc đổi:
fetch = FetchType.EAGER

(không khuyến khích nếu dữ liệu lớn)

Hoặc mở session trong view (OpenSessionInView) (Spring Boot mặc định có)