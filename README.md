# MazeDoku

## Đề tài 13 – Giải mê cung và Sudoku

- **Tên nhóm:** Nhóm 01
- **Lớp: 08**
- **Học phần:** Cấu trúc dữ liệu và giải thuật (DASA230179)
- **Giảng viên hướng dẫn:** Lê Quang Thái
- **Đơn vị:** Khoa Công nghệ thông tin, Trường Đại học Công nghệ Kỹ thuật TP.HCM

## Thành viên

| STT | MSSV | Họ và tên |
| ---: | --- | --- |
| 1 | 25162103 | Nguyễn Văn Quân |
| 2 | 25162127 | Nguyễn Khánh Trường |
| 3 | 25162062 | Phan Gia Khánh |
| 4 | 25162080 | Nguyễn Nhất Minh |

## Chạy chương trình

Chương trình chạy trên Java Console. Nhóm đã kiểm thử với JDK 17. Mở terminal tại thư mục chứa `README.md`, `De_tai_13/` và các tệp `.txt`, sau đó chạy lần lượt hai lệnh sau.

```sh
javac -encoding UTF-8 -d out De_tai_13/*.java
java -cp out De_tai_13.Main
```

| Menu | Chức năng | Cách sử dụng |
| --- | --- | --- |
| 1 | Tìm đường trong mê cung | Nhập tên tệp, chọn BFS để tìm đường ít bước nhất hoặc DFS để tìm một đường hợp lệ. |
| 2 | Sinh mê cung ngẫu nhiên | Nhập số hàng và số cột, mỗi chiều từ 3 trở lên. Nhập điểm đầu và điểm cuối theo dạng `hàng cột`, mỗi điểm một dòng. Chỉ số bắt đầu từ 0. |
| 3 | Tìm đường có chi phí nhỏ nhất | Nhập `maze_trong_so` để chạy Dijkstra. |
| 4 | Giải Sudoku | Nhập tên tệp, chọn quay lui cơ bản hoặc MRV để ưu tiên ô ít lựa chọn nhất. |
| 0 | Quay lại hoặc thoát | Quay về menu trước hoặc kết thúc chương trình nếu đang ở menu chính. |

Khi nhập tên tệp, có thể bỏ đuôi `.txt`. Với BFS, DFS và Sudoku, nhấn **Enter** để xem từng bước hoặc nhập **Q** rồi nhấn **Enter** để chạy đến kết quả.

## Ví dụ chạy thử

Để so sánh BFS và DFS trên cùng một mê cung, nhập lần lượt các dòng dưới đây khi chương trình hiển thị menu.

```text
1
maze_nhieu_duong
1
q
2
q
0
0
```

BFS tìm được đường dài 6 bước. DFS ưu tiên đi xuống nên tìm được đường dài 14 bước.

## Dữ liệu và kết quả kiểm thử

| Tệp | Kết quả |
| --- | --- |
| `maze_nhieu_duong.txt` | BFS đi 6 bước, DFS đi 14 bước. |
| `maze_khong_duong.txt` | BFS và DFS đều báo không có đường đi. |
| `maze_trung_dich.txt` | Điểm đầu trùng đích, cả hai thuật toán trả về 0 bước. |
| `maze_trong_so.txt` | Dijkstra tìm được đường dài 28 bước với tổng chi phí 36. |
| `sudoku_de.txt` | Quay lui cơ bản cần 8 bước, MRV cần 6 bước. |
| `sudoku_kho.txt` | Quay lui cơ bản cần 99.056 bước, MRV cần 17.016 bước. |
| `sudoku_sai_de.txt` | Chương trình báo đề không hợp lệ vì hàng đầu có hai số 4. |
| `sudoku_vo_nghiem.txt` | Chương trình báo không có lời giải. |

Với Sudoku, số bước bằng số lần đặt số cộng số lần gỡ số. Với mê cung, số bước là số lần di chuyển giữa hai ô liên tiếp trên đường tìm được.

## Tài liệu

- [Báo cáo đồ án (Word)](report/BaoCao.docx)
