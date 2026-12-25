package De_tai_13;

import java.util.Arrays;
import static De_tai_13.MazeUtils.*;

public class BFS {

    private final char[][] maze;
    private final int start, end, col;
    private final int[] q, cha;

    private char[][] map;
    private int dau, cuoi;
    private boolean demo; // Bật hoặc tắt mô phỏng

    // Khởi tạo đối tượng
    public BFS(char[][] maze, int start, int end) {
        this.maze = maze;
        this.start = start;
        this.end = end;
        this.col = maze[0].length;

        // Tổng số ô trong mê cung
        int n = maze.length * col;

        // Khởi tạo hàng đợi, mỗi ô được đưa vào tối đa một lần
        q = new int[n];
        dau = cuoi = 0;

        // Mảng cha vừa đánh dấu đã thăm vừa dùng để truy vết
        cha = new int[n];
        Arrays.fill(cha, UNVISITED);
        cha[start] = ROOT; // Ô bắt đầu không có cha
    }

    // Thuật toán BFS
    public void solve(boolean demo) {
        this.demo = demo;
        map = copyMaze(maze); // Giữ nguyên mê cung gốc

        // Đưa ô bắt đầu vào hàng đợi
        q[cuoi++] = start;

        // Trường hợp điểm đầu trùng điểm cuối
        if (start == end) {
            dau = 1; // Đã xét ô bắt đầu.
            ketQua();
            return;
        }

        while (dau < cuoi) {
            int u = q[dau++]; // Lấy ô đầu hàng đợi
            int truoc = cuoi; // Vị trí bắt đầu của các ô mới thêm

            // Duyệt 4 hướng theo thứ tự xuống, phải, lên, trái
            for (int k = 0; k < DIR.length; k++) {
                int v = layDinhKe(maze, u, k, 1);
                // Bỏ qua ô ngoài biên, ô tường hoặc ô đã thăm
                if (v == -1 || get(maze, v) == WALL || cha[v] != UNVISITED)
                    continue;

                // Lưu ô cha và đánh dấu v đã thăm
                cha[v] = u;
                // BFS tìm được đường ngắn nhất ngay lần đầu phát hiện đích
                if (v == end) {
                    ketQua();
                    return;
                }
                q[cuoi++] = v;
            }

            moPhong(u, truoc);
        }

        System.out.println("Khong co duong di");
    }

    // Mô phỏng từng bước
    private void moPhong(int u, int truoc) {
        if (demo) {
            // Đánh dấu các ô vừa thêm vào hàng đợi bằng dấu ?
            for (int i = truoc; i < cuoi; i++)
                set(map, q[i], WAITING);

            // Đánh dấu ô đang xét và in các ô mới thêm
            set(map, u, CURRENT);
            System.out.printf("%n[Buoc %d] Xet %s | Them: %s%n",
                    dau, toaDo(u, col),
                    truoc == cuoi ? "Khong co" : danhSach(q, truoc, cuoi, col));

            inMeCung(map);
            // In các ô còn chờ trong hàng đợi
            System.out.println("Queue: [" + danhSach(q, dau, cuoi, col) + "]");

            if (dau < cuoi) demo = tiepTuc(TIEP_TUC);
        }

        // Xét xong thì đánh dấu đã thăm, giữ S ở điểm đầu
        set(map, u, u == start ? START : VISITED);
    }

    // Truy vết và in kết quả
    private void ketQua() {
        if (demo)
            System.out.printf("%n[Buoc %d] Cham dich %s%n", dau, toaDo(end, col));

        // Các ô còn chờ cũng đã được phát hiện nên đánh dấu đã thăm
        for (int i = dau; i < cuoi; i++)
            set(map, q[i], VISITED);

        // Tận dụng mảng q để lưu đường đi từ cuối mảng về đầu
        int pos = q.length;
        // Lần theo mảng cha từ đích về điểm bắt đầu
        for (int u = end; u != ROOT; u = cha[u])
            q[--pos] = u;

        // Đánh dấu đường đi, giữ nguyên S và E
        for (int i = pos + 1; i < q.length - 1; i++)
            set(map, q[i], PATH);

        // In mê cung, số bước đi và danh sách tọa độ
        inKetQua(map, q, pos, q.length);
    }
}
