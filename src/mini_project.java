import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class mini_project{
    static String[] mssvList = new String[100];
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine(); // xóa bộ nhớ đệm

            switch (choice) {
                case 1:
                    hienthiDanhSach();
                    break;
                case 2:
                    themMSSV(sc);
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        sc.close();
    }
}

public static void hienThiDanhSach() {
    if (count == 0) {
        System.out.println("Danh sách MSSV trống!");
        return;
    }

    System.out.println("Danh sách MSSV:");
    for (int i = 0; i < count; i++) {
        System.out.println((i + 1) + ". " + mssvList[i]);
    }
}

public static void themMSSV(Scanner sc) {
    if (count >= 100) {
        System.out.println("Danh sách đã đầy!");
        return;
    }

    String regex = "^B\\d{7}$";
    Pattern pattern = Pattern.compile(regex);
    String mssv;

    while (true) {
        System.out.print("Nhập MSSV: ");
        mssv = sc.nextLine();

        Matcher matcher = pattern.matcher(mssv);
        if (matcher.matches()) {
            break;
        } else {
            System.out.println(" MSSV không đúng định dạng! Nhập lại.");
        }
    }

    mssvList[count++] = mssv;
    System.out.println(" Thêm MSSV thành công!");
}
