package De_tai_13;

import java.util.Arrays;
import java.util.Random;
import static De_tai_13.MazeUtils.*;

public class SinhMeCung {
    //Khởi tạo mê cung và duyệt DFS ngẫu nhiên
    static char[][] sinhMeCung(int row, int col, int start, int end) {
        // Ban đầu mọi ô là tường.
        char[][] maze = new char[row][col];
        for (char[] hang : maze) {
            Arrays.fill(hang, WALL);
        }

        Random rd = new Random();
        // Lưu tối đa bốn ô có thể mở rộng từ vị trí hiện tại.
        int[] ds = new int[DIR.length];
        // DFS nhảy hai ô nên mỗi chiều có tối đa một nửa số vị trí, làm tròn lên.
        int[] st = new int[((row + 1) / 2) * ((col + 1) / 2)];
        int top = 0;

        // Bắt đầu DFS ngay tại ô người dùng chọn.
        set(maze, start, OPEN);
        st[top++] = start;

        // Đỉnh ngăn xếp là ô đang đứng. Tiếp tục cho đến khi đã quay về hết.
        while (top > 0) {
            // Giữ u trên đỉnh để sau khi đi hết một nhánh có thể quay lại thử hướng khác.
            int u = st[top - 1];
            int v = chonDinhKe(maze, u, ds, rd);

            if (v == -1) {
                top--; // Hết hướng, quay lui.
            } else {
                // Chỉ nối với ô chưa mở nên mỗi ô mới có đúng một đường nối về phần đã sinh.
                moDuong(maze, u, v);
                st[top++] = v;
            }
        }
        // Nếu đích còn là tường, nối nó vào phần đường đã sinh.
        if (get(maze, end) == WALL) noiDich(maze, end);
        set(maze, end, END);
        set(maze, start, START); // Nếu hai vị trí trùng nhau thì giữ S.
        return maze;
    }

    // Chỉ cần mở đích nếu bên cạnh đã có đường đi.
    private static void noiDich(char[][] maze, int end) {
        // nếu 4 bên có ô mở thì không cần phá thêm tường.
        for (int k = 0; k < DIR.length; k++) {
            int v = layDinhKe(maze, end, k, 1);
            if (v != -1 && get(maze, v) == OPEN) return;
        }

        // Nếu đích bị bao kín, thì mở theo chiều dọc
        int col = maze[0].length;
        // nếu nằm hàng đầu tiên thì mở ô dọc dưới và ngược lại
        int benCanh = end < col ? end + col : end - col;
        set(maze, benCanh, OPEN);
    }

    //Chọn ngẫu nhiên một ô chưa mở
    private static int chonDinhKe(char[][] maze, int u, int[] ds, Random rd) {
        // Đặt lại số ứng viên ở mỗi lần chọn.
        int cnt = 0;

        for (int k = 0; k < DIR.length; k++) {
            // Nhảy hai ô để chừa một bức tường ở giữa.
            int v = layDinhKe(maze, u, k, 2);
            // ktra ô có ngoài biên hoặc chưa tới.
            if (v != -1 && get(maze, v) == WALL) {
                ds[cnt++] = v;
            }
        }
        // Chỉ chọn trong cnt phần tử vừa ghi. Không có lựa chọn thì trả về -1.
        return cnt == 0 ? -1 : ds[rd.nextInt(cnt)];
    }

    // Phá tường và mở ô mới
    private static void moDuong(char[][] maze, int u, int v) {
        // Hai ô nằm cùng hàng hoặc cùng cột, cách nhau hai bước nên mid là ô giữa.
        int mid = u + (v - u) / 2;

        // Mở ô nằm giữa để tạo lối đi liên tục từ u đến v.
        set(maze, mid, OPEN);
        set(maze, v, OPEN);
    }
}
