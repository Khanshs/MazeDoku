package De_tai_13;

import java.util.Arrays;
import java.util.PriorityQueue;
import static De_tai_13.MazeUtils.*;

public class Dijkstra {

    private final char[][] maze;
    private final int start, end, n;
    private final int[] dist, cha;
    private final PriorityQueue<int[]> pq;

    // Khởi tạo đối tượng
    public Dijkstra(char[][] maze, int start, int end) {
        this.maze = maze;
        this.start = start;
        this.end = end;
        this.n = maze.length * maze[0].length; // tổng số ô trong mê cung

        dist = new int[n]; // dist[u] lưu chi phí từ vị trí bắt đầu đi tới vị trí u;
        cha = new int[n]; // cha[u] lưu vị trí cần để đi tới vị trí u

        // Mỗi phần tử là {tổng chi phí, mã ô}, ưu tiên chi phí nhỏ nhất
        pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    }

    // Thuật toán Dijkstra
    public void solve() {

        // Khởi đầu tại S nên chưa tốn chi phí. Chỉ tính phí khi đi vào ô tiếp theo.
        Arrays.fill(dist, Integer.MAX_VALUE); // chi phí đi đến mọi ô là vô cùng vì chưa biết
        dist[start] = 0; // chi phí đi ô đầu tiên là 0
        cha[start] = ROOT; // ô bắt đầu kh có cha
        pq.offer(new int[]{0, start}); // thêm vị trí đầu tiên vào hàng đợi

        // Mỗi lượt chọn đường có tổng chi phí nhỏ nhất trong các đường đang chờ xét.
        while (!pq.isEmpty()) {
            int[] cur = pq.poll(); // lấy và xóa phần tử có chi phí bé nhất
            int d = cur[0], u = cur[1];

            // Bỏ qua nếu đã tìm được đường rẻ hơn đến u
            if (d > dist[u]) continue;

            // Chỉ kết thúc khi lấy đích ra khỏi hàng đợi ưu tiên
            if (u == end) {
                ketQua();
                return;
            }
            
            // Duyệt 4 hướng
            for (int k = 0; k < DIR.length; k++) {
                int v = layDinhKe(maze, u, k, 1);
                // Ktra đỉnh có hợp lệ không
                if (v == -1 || get(maze, v) == WALL) continue;

                int moi = d + chiPhi(get(maze, v)); // tính chi phí đi tới v
                if (moi >= dist[v]) continue; // bỏ qua nếu chi phí mới lớn hơn chi phí cũ

                // Đường qua u rẻ hơn nên cập nhật cả chi phí lẫn ô cha của v.
                dist[v] = moi;
                cha[v] = u;
                pq.offer(new int[]{moi, v}); // thêm vào hàng đợi
            }
        }

        // Đã xét hết các ô có thể đi tới từ S mà vẫn chưa gặp E.
        System.out.println("Khong co duong di");
    }

    // Chi phí đi vào ô số là giá trị của ô, ô trống và đích tốn 1
    private int chiPhi(char ch) {
        return ch >= '1' && ch <= '9' ? ch - '0' : 1;
    }

    // Truy vết và in kết quả
    private void ketQua() {
        // Chỉ đánh dấu đường đi trên bản sao để giữ nguyên trọng số trong mê cung gốc.
        char[][] map = copyMaze(maze);

        // Đi ngược theo mảng cha, ghi từ cuối mảng để có thứ tự từ S đến E
        int[] path = new int[n];
        int pos = n;
        // Mỗi lần lùi về ô cha, giảm pos trước khi ghi. Vòng lặp dừng sau khi ghi S.
        for (int u = end; u != ROOT; u = cha[u])
            path[--pos] = u;

        // Đánh dấu đường đi trên mê cung.
        for (int i = pos + 1; i < path.length - 1; i++)
            set(map, path[i], PATH);

        // Số bước đếm số lần di chuyển. Tổng chi phí cộng trọng số các ô đã đi vào.
        inKetQua(map, path, pos, path.length);
        System.out.println("Tong chi phi: " + dist[end]);
    }
}
