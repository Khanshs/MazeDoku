package De_tai_13;

import java.util.Arrays;
import static De_tai_13.MazeUtils.*;

public class DFS {

    private final char[][] maze;
    private final int start, end, col;
    private final int[] st, idx;

    private char[][] map;
    private int top, step;
    private boolean demo; // Bật hoặc tắt mô phỏng

    // Khởi tạo đối tượng
    public DFS(char[][] maze, int start, int end) {
        this.maze = maze;
        this.start = start;
        this.end = end;
        this.col = maze[0].length;

        // Tổng số ô trong mê cung
        int n = maze.length * col;

        // Khởi tạo ngăn xếp
        st = new int[n];
        top = 0;

        // idx[u] lưu hướng tiếp theo cần xét, UNVISITED nghĩa là chưa thăm
        idx = new int[n];
        Arrays.fill(idx, UNVISITED);
        idx[start] = 0;
    }

    // Thuật toán DFS
    public void solve(boolean demo) {
        this.demo = demo;
        map = copyMaze(maze); // Giữ nguyên mê cung gốc

        // Đưa ô bắt đầu vào ngăn xếp
        st[top++] = start;

        // Trường hợp điểm đầu trùng điểm cuối
        if (start == end) {
            ketQua();
            return;
        }

        moPhong(start, false);

        while (top > 0) {
            int u = st[top - 1]; // Xem ô trên đỉnh ngăn xếp

            // Đã xét hết 4 hướng thì quay lui
            if (idx[u] == DIR.length) {
                top--;
                moPhong(u, true);
                continue;
            }

            // Lấy ô kề rồi tăng chỉ số để lần sau xét hướng tiếp theo
            int v = layDinhKe(maze, u, idx[u]++, 1);
            // Bỏ qua ô ngoài biên, ô tường hoặc ô đã thăm
            if (v == -1 || get(maze, v) == WALL || idx[v] != UNVISITED)
                continue;

            // Đánh dấu đã thăm và đưa ô mới vào ngăn xếp
            idx[v] = 0;
            st[top++] = v;

            // Dừng ngay khi tìm thấy đích
            if (v == end) {
                ketQua();
                return;
            }
            moPhong(v, false);
        }

        System.out.println("Khong co duong di");
    }

    // Mô phỏng từng bước
    private void moPhong(int u, boolean quayLui) {
        // Đánh dấu * cho đường đang đi và x cho ô đã quay lui
        if (u != start)
            set(map, u, quayLui ? BACKTRACK : PATH);

        if (!demo || top == 0) return;

        // Sau khi quay lui, ô hiện tại là đỉnh mới của ngăn xếp
        int current = st[top - 1];
        System.out.printf("%n[Buoc %d] %s %s%n",
                ++step, quayLui ? "Quay lui ve" : "Xet", toaDo(current, col));

        // Tạm đặt @ ở ô hiện tại rồi khôi phục ký hiệu sau khi in
        char old = get(map, current);
        set(map, current, CURRENT);
        inMeCung(map);
        set(map, current, old);

        // In các ô trong ngăn xếp từ đáy đến đỉnh
        System.out.println("Stack: [" + danhSach(st, 0, top, col) + "]");
        demo = tiepTuc(TIEP_TUC);
    }

    // In kết quả
    private void ketQua() {
        if (demo)
            System.out.printf("%n[Buoc %d] Cham dich %s%n", ++step, toaDo(end, col));

        // Ngăn xếp đã lưu đường đi từ điểm đầu đến đích
        inKetQua(map, st, 0, top);
    }
}
