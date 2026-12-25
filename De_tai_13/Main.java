package De_tai_13;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static De_tai_13.MazeUtils.*;
import static De_tai_13.SinhMeCung.sinhMeCung;

public class Main {

    public static void main(String[] args) {
        String menu = "\n1. BFS / DFS | 2. Sinh me cung | 3. Dijkstra | 4. Sudoku | 0. Thoat\nChon: ";
        while (true) {
            String ch = docChon(menu);
            if (ch.equals("0")) return;
            if (ch.equals("2")) {
                sinhVaInMeCung();
                continue;
            }
            if (!ch.matches("[134]")) continue;

            String path = docChon("Ten file (co the bo .txt, 0 de quay lai): ");
            if (path.isEmpty() || path.equals("0")) continue;
            if (!new File(path).isFile() && !path.endsWith(".txt")) path += ".txt";
            if (!new File(path).isFile()) {
                System.out.println("Khong tim thay " + path);
                continue;
            }

            if (ch.equals("4")) giaiSudoku(path);
            else docFile(path, ch.equals("3"));
        }
    }

    private static void sinhVaInMeCung() {
        try {
            int r = Integer.parseInt(docChon("Nhap so hang (>= 3): "));
            int c = Integer.parseInt(docChon("Nhap so cot (>= 3): "));
            // Chấp nhận cả kích thước chẵn và lẻ.
            if (r < 3 || c < 3) {
                System.out.println("So hang va so cot phai >= 3.");
                return;
            }
            int start = nhapViTri("bat dau", r, c);
            int end = nhapViTri("ket thuc", r, c);
            if (start == -1 || end == -1) {
                System.out.println("Can nhap hai so hang cot trong pham vi me cung.");
                return;
            }

            char[][] maze = sinhMeCung(r, c, start, end);
            inMeCung(maze);
            giaiMeCung(maze, start, end);
        } catch (NumberFormatException e) {
            System.out.println("Gia tri khong phai so nguyen.");
        }
    }

    // Nhập một cặp tọa độ trên cùng dòng, ví dụ 1 3.
    private static int nhapViTri(String ten, int row, int col) {
        String[] xy = docChon("O " + ten + " (hang 0-" + (row - 1)
                + ", cot 0-" + (col - 1) + ", nhap hang cot): ").split("\\s+");
        if (xy.length != 2) return -1;

        int x = Integer.parseInt(xy[0]);
        int y = Integer.parseInt(xy[1]);
        if (x < 0 || x >= row || y < 0 || y >= col) return -1;
        return x * col + y;
    }

    // ===== 3. Đọc file mê cung (dùng chung cho BFS / DFS / Dijkstra) =====
    // Dòng 1: số hàng, số cột. Dòng 2: hàng cột đầu, hàng cột cuối. Tiếp theo là lưới ký tự.
    private static void docFile(String path, boolean isDijkstra) {
        try (Scanner f = new Scanner(new File(path))) {
            int row = f.nextInt(), col = f.nextInt();
            // Đọc lần lượt hàng và cột rồi đổi thành mã ô theo công thức hàng * số cột + cột.
            int start = f.nextInt() * col + f.nextInt();
            int end = f.nextInt() * col + f.nextInt();
            f.nextLine(); // bỏ ký tự xuống dòng

            // Đọc nguyên từng dòng để giữ các khoảng trắng biểu diễn lối đi.
            char[][] maze = new char[row][];
            for (int r = 0; r < row; r++)
                maze[r] = f.nextLine().toCharArray();

            // Ghi S sau E để ô đầu trùng đích vẫn hiển thị S.
            set(maze, end, END);
            set(maze, start, START);

            // Mê cung có trọng số chạy Dijkstra. Mê cung thường cho phép chọn BFS hoặc DFS.
            if (isDijkstra) new Dijkstra(maze, start, end).solve();
            else giaiMeCung(maze, start, end);
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay " + path);
        }
    }

    private static void giaiMeCung(char[][] maze, int start, int end) {
        while (true) {
            String ch = docChon("1. BFS | 2. DFS | 0. Quay lai: ");
            if (ch.equals("0")) return;
            if (!ch.matches("[12]")) continue;

            boolean bfs = ch.equals("1");
            boolean demo = tiepTuc(CHON_CHE_DO);
            if (demo) inChuThich(bfs);
            if (bfs) new BFS(maze, start, end).solve(demo);
            else new DFS(maze, start, end).solve(demo);
        }
    }

    private static void giaiSudoku(String path) {
        while (true) {
            String ch = docChon("1. Co ban | 2. Nang cao (MRV) | 0. Quay lai: ");
            if (ch.equals("0")) return;
            if (!ch.equals("1") && !ch.equals("2")) continue;

            // Đọc lại đề vì mỗi lần giải đều điền số trực tiếp vào bảng.
            int[][] board = docSudoku(path);
            // Tham số đầu bật mô phỏng. Tham số sau bật MRV khi người dùng chọn 2.
            if (board != null)
                new Sudoku(board).solve(tiepTuc(CHON_CHE_DO), ch.equals("2"));
        }
    }

    // Đọc 81 số theo từng hàng. Số 0 là ô trống, các số từ 1 đến 9 là dữ kiện.
    private static int[][] docSudoku(String path) {
        try (Scanner f = new Scanner(new File(path))) {
            int[][] a = new int[9][9];
            for (int r = 0; r < 9; r++)
                for (int c = 0; c < 9; c++)
                    a[r][c] = f.nextInt();
            return a;
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay " + path);
            return null;
        }
    }

    private static String docChon(String prompt) {
        System.out.print(prompt);
        // Khi hết dữ liệu nhập, trả về 0 để thoát khỏi menu hiện tại.
        return sc.hasNextLine() ? sc.nextLine().trim() : "0";
    }

    // BFS hiển thị các ô đang chờ, DFS hiển thị đường đang đi và các ô đã quay lui.
    private static void inChuThich(boolean isBFS) {
        System.out.println("@ Hien tai | # Tuong | S Dau | E Dich");
        System.out.println(isBFS
                ? "? Trong Queue | . Da tham | * Duong di"
                : "* Dang di | x Da quay lui");
    }
}
