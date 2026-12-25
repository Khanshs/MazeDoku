package De_tai_13;

import static De_tai_13.MazeUtils.*;

public class Sudoku {

    private final int[][] board;

    // mảng đánh dấu hàng cột khối
    private boolean[][] row;
    private boolean[][] col;
    private boolean[][] box;

    // Lưu vị trí các ô trống
    private final int[] empty = new int[81];
    private int count;

    // thu đếm lần đặt số hợp lệ, lui đếm lần gỡ số khi nhánh đang thử thất bại.
    private long thu, lui;
    // demo điều khiển việc in từng bước, mrv điều khiển thứ tự chọn ô.
    private boolean demo, mrv;

    public Sudoku(int[][] board) {
        this.board = board;
    }

    // ===== 2. Khởi tạo và giải Sudoku =====

    public void solve(boolean demo, boolean mrv) {
        this.mrv = mrv;
        this.demo = demo;

        // Dùng 10 cột để lấy trực tiếp các số từ 1 đến 9 làm chỉ số. Cột 0 bỏ trống.
        row = new boolean[9][10];
        col = new boolean[9][10];
        box = new boolean[9][10];

        count = 0; 
        thu = lui = 0;

        // Quét đề một lần để lưu các ô trống và đánh dấu các số đã cho.
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int num = board[r][c];
                if (num == 0) {
                    // Gộp hàng và cột thành một mã từ 0 đến 80 để có thể đổi thứ tự xét ô.
                    empty[count++] = r * 9 + c;
                    continue;
                }
                // Kiểm tra phạm vi trước khi tra mảng, rồi kiểm tra số trùng trước khi đánh dấu.
                if (num < 1 || num > 9 || !check(r, c, num)) {
                    System.out.println("De bai khong hop le!");
                    return;
                }
                mark(r, c, num, true);
            }
        }

        // gọi hàm
        if (backtrack(0)) {
            System.out.println("\nGiai thanh cong!");
            // Truyền -1 để in bảng hoàn chỉnh mà không đánh dấu riêng ô nào.
            inSudoku(-1);
        } else {
            System.out.println("Khong co loi giai!");
        }

        System.out.println("So lan thu: " + thu);
        System.out.println("So lan quay lui: " + lui);
        System.out.println("Tong so buoc: " + (thu + lui));
    }

    // ===== 3. Thuật toán quay lui =====

    private boolean backtrack(int i) {
        // ktra đặt hết chổ rồi return true
        if (i == count) return true;

        // Cơ bản đi theo thứ tự, MRV ưu tiên ô ít lựa chọn nhất.
        int best = mrv ? timOItLuaChon(i) : i;
        // Giá trị -1 báo có ô không thể điền số nào nên phải quay lui ngay.
        if (best == -1) return false;
        // Đưa ô được chọn về vị trí i để hai chế độ dùng chung vòng thử số.
        if (best != i) swap(i, best);

        // Đổi mã ô về hàng và cột bằng phép chia nguyên và chia lấy dư.
        int r = empty[i] / 9;
        int c = empty[i] % 9;

        for (int num = 1; num <= 9; num++) {

            // Bỏ qua số đã xuất hiện trong hàng, cột hoặc khối 3 x 3 của ô đang xét.
            if (!check(r, c, num)) continue;

            // Đặt số
            board[r][c] = num;
            mark(r, c, num, true);
            thu++;

            // Ô cuối sẽ xuất hiện trong kết quả nên không in lại ở bước mô phỏng.
            if (i < count - 1)
                moPhong(empty[i], num, false);

            // Giải ô tiếp theo
            if (backtrack(i + 1)) return true;

            // Quay lui
            // Gỡ số vừa thử và bỏ cả ba dấu để có thể thử một lựa chọn khác.
            board[r][c] = 0;
            mark(r, c, num, false);
            lui++;

            moPhong(empty[i], num, true);
        }

        // Hết số để thử, trả lại thứ tự ô trống trước khi quay về lần gọi trước.
        if (best != i) swap(i, best);
        return false;
    }

    // ===== 4. Tìm ô trống có ít lựa chọn hợp lệ nhất (MRV) =====
    private int timOItLuaChon(int i) {
        // Một ô có tối đa 9 lựa chọn nên đặt min ban đầu là 10 để nhận ô đầu tiên.
        int best = i, min = 10;

        // Chỉ xét các ô từ i trở đi vì các ô trước i đã có số.
        for (int j = i; j < count; j++) {
            int r = empty[j] / 9, c = empty[j] % 9;
            int dem = 0;
            for (int num = 1; num <= 9; num++) {
                if (check(r, c, num)) dem++;
                // Khi đã đếm đủ min lựa chọn, ô này không thể tốt hơn ô đang được ưu tiên.
                if (dem >= min) break;
            }

            // Một ô không còn số hợp lệ là đủ để kết luận nhánh hiện tại không có lời giải.
            if (dem == 0) return -1;
            if (dem < min) {
                min = dem;
                best = j;
            }
        }
        return best;
    }

    // đổi chổ
    private void swap(int a, int b) {
        int tmp = empty[a];
        empty[a] = empty[b];
        empty[b] = tmp;
    }

    // Kiểm tra số hợp lệ
    private boolean check(int r, int c, int num) {
        int b = r / 3 * 3 + c / 3;

        // Số num chỉ hợp lệ khi cả ba vị trí đánh dấu đều là false.
        return !row[r][num]
            && !col[c][num]
            && !box[b][num];
    }

    //Đánh dấu và bỏ đánh dấu
    private void mark(int r, int c, int num, boolean val) {
        int b = r / 3 * 3 + c / 3;

        // Đặt số dùng true, gỡ số dùng false. Cả ba mảng phải được cập nhật cùng lúc.
        row[r][num] = val;
        col[c][num] = val;
        box[b][num] = val;
    }

    // ===== 7. Mô phỏng từng bước =====

    private void moPhong(int pos, int num, boolean quayLui) {
        // Khi tắt mô phỏng, thuật toán vẫn đặt số, quay lui và đếm bước bình thường.
        if (!demo) return;

        String action = quayLui ? "Quay lui, go" : "Dat";

        // Mỗi lần đặt hoặc gỡ số là một bước. Cộng 1 để hiển thị hàng và cột từ 1 đến 9.
        System.out.printf(
            "%n[Buoc %d] O (%d,%d) | %s %d%n",
            thu + lui, pos / 9 + 1, pos % 9 + 1, action, num
        );

        inSudoku(pos);

        System.out.printf("Thu: %d | Quay lui: %d%n", thu, lui);

        // Nhập Q để các lần gọi đệ quy tiếp theo chạy thẳng đến kết quả.
        demo = tiepTuc(TIEP_TUC);
    }

    // ===== 8. In bảng Sudoku =====

    private void inSudoku(int pos) {
        for (int r = 0; r < 9; r++) {

            // Kẻ đường phân cách sau mỗi nhóm ba hàng và ba cột.
            if (r == 3 || r == 6)
                System.out.println("---------+---------+---------");

            for (int c = 0; c < 9; c++) {

                if (c == 3 || c == 6)
                    System.out.print("|");

                int num = board[r][c];

                // Đặt dấu ngoặc quanh ô vừa thay đổi. [x] là ô vừa gỡ số, dấu chấm là ô trống khác.
                if (r * 9 + c == pos)
                    System.out.print("[" + (num == 0 ? "x" : num) + "]");
                else
                    System.out.print(" " + (num == 0 ? "." : num) + " ");
            }

            System.out.println();
        }
    }
}
