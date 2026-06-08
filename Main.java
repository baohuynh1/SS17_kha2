import java.util.Scanner;

public class Main {

    static TaskManagement tm = new TaskManagement();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            System.out.print("👉 Chọn chức năng: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Vui lòng nhập số từ 1–7.");
                continue;
            }

            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> tm.listTasks();
                case 3 -> handleUpdate();
                case 4 -> handleDelete();
                case 5 -> handleSearch();
                case 6 -> tm.taskStatistics();
                case 7 -> {
                    System.out.println("👋 Tạm biệt!");
                    sc.close();
                    return;
                }
                default -> System.out.println("⚠️  Lựa chọn không hợp lệ (1–7).");
            }
        }
    }

    //Thêm công việc
    static void handleAdd() {
        System.out.print("Tên công việc: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("⚠️  Tên công việc không được bỏ trống.");
            return;
        }

        System.out.println("Trạng thái:");
        System.out.println("  1. Chưa hoàn thành");
        System.out.println("  2. Đã hoàn thành");
        System.out.print("Chọn (1/2): ");
        String statusChoice = sc.nextLine().trim();

        String status = switch (statusChoice) {
            case "1" -> "chưa hoàn thành";
            case "2" -> "đã hoàn thành";
            default  -> {
                System.out.println("⚠️  Lựa chọn không hợp lệ, mặc định: chưa hoàn thành.");
                yield "chưa hoàn thành";
            }
        };

        tm.addTask(name, status);
    }

    // Cập nhật
    static void handleUpdate() {
        int id = readInt("Nhập ID công việc: ");
        if (id == -1) return;

        System.out.println("Trạng thái mới:");
        System.out.println("  1. Chưa hoàn thành");
        System.out.println("  2. Đã hoàn thành");
        System.out.print("Chọn (1/2): ");
        String statusChoice = sc.nextLine().trim();

        String status = switch (statusChoice) {
            case "1" -> "chưa hoàn thành";
            case "2" -> "đã hoàn thành";
            default  -> {
                System.out.println("⚠️  Không hợp lệ.");
                yield null;
            }
        };

        if (status != null) tm.updateTaskStatus(id, status);
    }

    //Xóa
    static void handleDelete() {
        int id = readInt("Nhập ID công việc cần xóa: ");
        if (id == -1) return;
        tm.deleteTask(id);
    }

    // Tìm kiếm
    static void handleSearch() {
        System.out.print("Nhập tên cần tìm: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("⚠️  Tên tìm kiếm không được bỏ trống.");
            return;
        }
        tm.searchTaskByName(name);
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Phải nhập số nguyên.");
            return -1;
        }
    }

    // --- In menu ---
    static void printMenu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       ✅ QUẢN LÝ TO-DO LIST       ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Thêm công việc               ║");
        System.out.println("║  2. Xem danh sách công việc      ║");
        System.out.println("║  3. Cập nhật trạng thái          ║");
        System.out.println("║  4. Xóa công việc                ║");
        System.out.println("║  5. Tìm kiếm công việc           ║");
        System.out.println("║  6. Thống kê công việc           ║");
        System.out.println("║  7. Thoát                        ║");
        System.out.println("╚══════════════════════════════════╝");
    }
}