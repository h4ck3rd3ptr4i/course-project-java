import java.util.Scanner;

public class MainConsole {
    private static Management management = new Management();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int chon = -1;
        do {
            System.out.println("\n========= QUẢN LÝ GIÁM ĐỐC (TH3) =========");
            System.out.println("1. Tạo mới danh sách (làm rỗng danh sách)");
            System.out.println("2. Thêm Giám đốc Tài chính (CFO)");
            System.out.println("3. Thêm Giám đốc Kỹ thuật (CTO)");
            System.out.println("4. Xóa giám đốc theo mã");
            System.out.println("5. In danh sách giám đốc");
            System.out.println("6. Ghi danh sách ra file nhị phân (giamdoc.dat)");
            System.out.println("7. Tải danh sách từ file nhị phân (giamdoc.dat)");
            System.out.println("8. Ghi danh sách ra file văn bản (giamdoc.txt)");
            System.out.println("9. Tải danh sách từ file văn bản (giamdoc.txt)");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng: ");

            try {
                chon = Integer.parseInt(scanner.nextLine());
                switch (chon) {
                    case 1:
                        management.taoDS();
                        break;
                    case 2:
                        nhapVaThemGiamDoc(true);
                        break;
                    case 3:
                        nhapVaThemGiamDoc(false);
                        break;
                    case 4:
                        System.out.print("Nhập mã giám đốc cần xóa: ");
                        String maXoa = scanner.nextLine();
                        if (management.xoaDS(maXoa)) {
                            System.out.println("Đã xóa thành công giám đốc mã: " + maXoa);
                        } else {
                            System.out.println("Không tìm thấy giám đốc có mã: " + maXoa);
                        }
                        break;
                    case 5:
                        management.inDS();
                        break;
                    case 6:
                        management.ghiFileNhiPhan("giamdoc.dat");
                        break;
                    case 7:
                        management.taiFileNhiPhan("giamdoc.dat");
                        break;
                    case 8:
                        management.ghiFileVanBan("giamdoc.txt");
                        break;
                    case 9:
                        management.taiFileVanBan("giamdoc.txt");
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập liệu: Vui lòng nhập đúng định dạng số!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        } while (chon != 0);
    }

    private static void nhapVaThemGiamDoc(boolean isCFO) throws Exception {
        System.out.print("Nhập mã giám đốc: ");
        String ma = scanner.nextLine();
        System.out.print("Nhập họ tên: ");
        String hoTen = scanner.nextLine();
        System.out.print("Nhập chức vụ: ");
        String chucVu = scanner.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        double luongCB = Double.parseDouble(scanner.nextLine());

        if (isCFO) {
            System.out.print("Nhập thưởng tài chính: ");
            double thuong = Double.parseDouble(scanner.nextLine());
            management.themDS(new GiamDocTaiChinh(ma, hoTen, chucVu, luongCB, thuong));
        } else {
            System.out.print("Nhập phụ cấp công nghệ: ");
            double phuCap = Double.parseDouble(scanner.nextLine());
            management.themDS(new GiamDocKyThuat(ma, hoTen, chucVu, luongCB, phuCap));
        }
        System.out.println("Thêm giám đốc thành công!");
    }
}