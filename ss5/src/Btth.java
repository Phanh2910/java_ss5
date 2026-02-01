import java.util.Scanner;

public class Btth {
    private static int limit = 100;
    private static String[] StudentId = new String[limit];
    private static int currentSize = 0;
    private static Scanner scanner = new Scanner(System.in);
    private static String studentIdRegex = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            System.out.print("Chọn chức năng: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Vui lòng chọn");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: hienThiDanhSach();
                    break;
                case 2: themMoiStudentId();
                    break;
                case 3: capNhatStudentId();
                    break;
                case 4: xoaStudentId();
                    break;
                case 6: System.out.println("Buh Bye☝️🤓");
                    break;
                default: System.out.println("Lựa chọn ko phù hợp");
            }
        } while (choice != 6);
    }

    private static void printMenu() {
        System.out.println("1. Hiển thị");
        System.out.println("2. Thêm (B và 7 số đằng sau)");
        System.out.println("3. Cập nhật");
        System.out.println("4. Xóa");
        System.out.println("5. Tìm kiếm");
        System.out.println("6. Thoát");
    }

    private static void hienThiDanhSach() {
        if (currentSize == 0) {
            System.out.println("Danh sách hiện đang trống");
            return;
        }
        for (int i = 0; i < currentSize; i++) {
            System.out.printf("%d.%s\n", (i + 1), StudentId[i]);
        }
    }

    private static void themMoiStudentId() {
        if (currentSize >= limit) {
            System.out.println("Danh sách đầy");
            return;
        }
        StudentId[currentSize] = nhapVaKiemTra();
        currentSize++;
        System.out.println("Thành công");
    }

    private static void capNhatStudentId() {
        System.out.print("Nhập vị trí (1 - " + currentSize + "): ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine();
        if (index < 0 || index >= currentSize) {
            System.out.println("Vị trí không hợp lệ");
            return;
        }
        StudentId[index] = nhapVaKiemTra();
        System.out.println("Cập nhật thành công");
    }

    private static void xoaStudentId() {
        System.out.print("Nhập mã cần xóa: ");
        String target = scanner.nextLine();
        int foundIndex = -1;
        for (int i = 0; i < currentSize; i++) {
            if (StudentId[i].equalsIgnoreCase(target)) {
                foundIndex = i;
                break;
            }
        }

    }

    private static String nhapVaKiemTra() {
        String input;
        while (true) {
            System.out.print("Nhập mã: ");
            input = scanner.nextLine().trim();
            if (input.matches(studentIdRegex)) {
                return input;
            }
            System.out.println("Sai");
        }
    }
}