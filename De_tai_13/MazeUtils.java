package De_tai_13;

import java.util.Scanner;

public class MazeUtils {
    // Menu và mô phỏng dùng chung một bộ đọc để nhận các dòng nhập từ bàn phím.
    static final Scanner sc = new Scanner(System.in);

    // ===== 1. Quy ước ô và trạng thái duyệt =====
    static final char OPEN = ' ', WALL = '#', START = 'S', END = 'E';
    static final char CURRENT = '@', WAITING = '?', VISITED = '.', PATH = '*', BACKTRACK = 'x';
    static final int UNVISITED = -2;
    static final int ROOT = -1;

    // Thứ tự duyệt: xuống, phải, lên, trái.
    static final int[][] DIR = {
        {1, 0}, {0, 1}, {-1, 0}, {0, -1}
    };

    // Đọc và ghi ô theo mã số
    static char get(char[][] maze, int u) {
        // Chia lấy phần nguyên để tìm hàng, lấy phần dư để tìm cột.
        int col = maze[0].length;
        return maze[u / col][u % col];
    }

    // Đổi mã u về tọa độ rồi ghi ký hiệu vào đúng ô trong mảng được truyền vào.
    static void set(char[][] maze, int u, char val) {
        int col = maze[0].length;
        maze[u / col][u % col] = val;
    }
    
    // Tọa độ mê cung bắt đầu từ (0,0).
    static String toaDo(int u, int col) {
        return "(" + u / col + "," + u % col + ")";
    }

    // Kiểm tra có nằm trong biên không?
    static boolean hopLe(char[][] maze, int x, int y) {
        return x >= 0 && x < maze.length && y >= 0 && y < maze[0].length;
    }

    // lấy đỉnh kề theo số bước
    static int layDinhKe(char[][] maze, int u, int k, int buoc) {
        int col = maze[0].length;

        int x = u / col + DIR[k][0] * buoc;
        int y = u % col + DIR[k][1] * buoc;

        // Kiểm tra hợp lệ trả về vị trí không thì trả về -1
        return hopLe(maze, x, y) ? x * col + y : -1;
    }

    // Copy mê cung.
    static char[][] copyMaze(char[][] maze) {
        char[][] map = new char[maze.length][];
        for (int i = 0; i < maze.length; i++) map[i] = maze[i].clone();
        return map;
    }

    // Chuyển các vị trí ô thành tọa độ
    static String danhSach(int[] a, int from, int to, int col) {
        StringBuilder s = new StringBuilder();
        for (int i = from; i < to; i++) {
            if (i > from) s.append(", ");
            s.append(toaDo(a[i], col));
        }
        return s.toString();
    }

    // In mê cung
    static void inMeCung(char[][] map) {
        // Chừa khoảng trống cho số thứ tự hàng rồi in các chỉ số cột phía trên.
        System.out.print("   ");
        for (int j = 0; j < map[0].length; j++)
            System.out.printf("%3d", j);

        for (int i = 0; i < map.length; i++) {
            // Mỗi ô và mỗi chỉ số chiếm ba vị trí để các cột thẳng hàng.
            System.out.printf("%n%3d", i);
            for (char cell : map[i])
                System.out.printf("%3c", cell);
        }
        System.out.println();
    }

    // BFS và Dijkstra lưu đường đi ở cuối mảng. DFS dùng phần đang có trong ngăn xếp.
    static void inKetQua(char[][] map, int[] path, int from, int to) {
        inMeCung(map);
        System.out.println("So buoc di: " + (to - from - 1));
        System.out.println("Duong di: " + danhSach(path, from, to, map[0].length));
    }

    // Dùng chung thông báo cho BFS, DFS và Sudoku.
    static final String CHON_CHE_DO = "Enter: Tung buoc | Q: Chi xem ket qua > ";
    static final String TIEP_TUC = "Enter: Tiep tuc | Q: Chay den het > ";

    static boolean tiepTuc(String msg) {
        System.out.print(msg);
        if (!sc.hasNextLine()) return false;

        // Enter để xem từng bước, q hoặc Q để chạy đến kết quả.
        return !sc.nextLine().trim().equalsIgnoreCase("q");
    }
}
