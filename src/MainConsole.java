import java.util.Scanner;

public class MainConsole {
    private static Management management = new Management();
    private static Scanner scanner = new Scanner(System.in);

    @FunctionalInterface
    private interface FieldSetter {
        void accept(String rawInput) throws Exception;
    }

    public static void main(String[] args) {
        int chon = -1;
        do {
            hienMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            try {
                chon = Integer.parseInt(scanner.nextLine().trim());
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
                            System.out.println("Đã xóa thành công giám đốc mã: " + maXoa.trim());
                        } else {
                            System.out.println("Không tìm thấy giám đốc có mã: " + maXoa.trim());
                        }
                        break;
                    case 5:
                        management.inDS();
                        break;
                    case 6:
                        System.out.print("Nhập mã giám đốc cần tìm: ");
                        String maTim = scanner.nextLine();
                        GiamDoc gdTim = management.timKiemTheoMa(maTim);
                        if (gdTim != null) {
                            System.out.println("Tìm thấy: " + gdTim);
                        } else {
                            System.out.println("Không tìm thấy giám đốc có mã: " + maTim.trim());
                        }
                        break;
                    case 7:
                        management.sapXepTheoLuong();
                        management.inDS();
                        break;
                    case 8:
                        System.out.printf("Tổng lương toàn bộ giám đốc: %,.0f%n", management.tongLuong());
                        break;
                    case 9:
                        System.out.print("Nhập mã giám đốc cần thao tác nghiệp vụ: ");
                        String maNV = scanner.nextLine();
                        GiamDoc gdNV = management.timKiemTheoMa(maNV);
                        if (gdNV != null) {
                            menuNghiepVu(gdNV);
                        } else {
                            System.out.println("Không tìm thấy giám đốc có mã: " + maNV.trim());
                        }
                        break;
                    case 10:
                        management.ghiFileNhiPhan("giamdoc.dat");
                        break;
                    case 11:
                        management.taiFileNhiPhan("giamdoc.dat");
                        break;
                    case 12:
                        management.ghiFileVanBan("giamdoc.txt");
                        break;
                    case 13:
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

    private static void hienMenu() {
        System.out.println("\n========= QUẢN LÝ GIÁM ĐỐC (TH1 + TH2 + TH3) =========");
        System.out.println("1. Tạo mới danh sách (làm rỗng danh sách)");
        System.out.println("2. Thêm Giám đốc Tài chính (CFO)");
        System.out.println("3. Thêm Giám đốc Kỹ thuật (CTO)");
        System.out.println("4. Xóa giám đốc theo mã");
        System.out.println("5. In danh sách giám đốc");
        System.out.println("6. Tìm kiếm giám đốc theo mã");
        System.out.println("7. Sắp xếp danh sách theo lương");
        System.out.println("8. Tính tổng lương toàn bộ giám đốc");
        System.out.println("9. Thao tác nghiệp vụ giám đốc (theo mã)");
        System.out.println("10. Ghi danh sách ra file nhị phân (giamdoc.dat)");
        System.out.println("11. Tải danh sách từ file nhị phân (giamdoc.dat)");
        System.out.println("12. Ghi danh sách ra file văn bản (giamdoc.txt)");
        System.out.println("13. Tải danh sách từ file văn bản (giamdoc.txt)");
        System.out.println("0. Thoát chương trình");
        System.out.print("Chọn chức năng: ");
    }

    /** Đọc và kiểm tra dữ liệu từng trường theo thời gian thực cho đến khi hợp lệ. */
    private static boolean promptUntilValid(String prompt, FieldSetter setter) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return false;
            }
            String input = scanner.nextLine();
            try {
                setter.accept(input);
                return true;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập liệu: Vui lòng nhập đúng định dạng số!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    private static void nhapVaThemGiamDoc(boolean laTaiChinh) {
        GiamDoc gd = laTaiChinh ? new GiamDocTaiChinh() : new GiamDocKyThuat();

        if (!promptUntilValid("Nhập mã giám đốc: ", s -> {
            gd.setMaGiamDoc(s);
            if (management.timKiemTheoMa(gd.getMaGiamDoc()) != null) {
                throw new Exception("Mã giám đốc '" + gd.getMaGiamDoc() + "' đã tồn tại!");
            }
        })) {
            return;
        }
        if (!promptUntilValid("Nhập họ tên: ", gd::setHoTen)) {
            return;
        }
        if (!promptUntilValid("Nhập chức vụ: ", gd::setChucVu)) {
            return;
        }
        if (!promptUntilValid("Nhập lương cơ bản: ", s -> gd.setLuongCoBan(Double.parseDouble(s.trim())))) {
            return;
        }
        if (!promptUntilValid("Nhập số năm kinh nghiệm: ", s -> gd.setSoNamKinhNghiem(Integer.parseInt(s.trim())))) {
            return;
        }
        if (!promptUntilValid("Nhập hạn mức phê duyệt: ", s -> gd.setHanMucPheDuyet(Double.parseDouble(s.trim())))) {
            return;
        }

        if (laTaiChinh) {
            GiamDocTaiChinh cfo = (GiamDocTaiChinh) gd;
            if (!promptUntilValid("Nhập thưởng tài chính: ", s -> cfo.setThuongTaiChinh(Double.parseDouble(s.trim())))) {
                return;
            }
            if (!promptUntilValid("Nhập ngân sách quản lý: ", s -> cfo.setNganSachQuanLy(Double.parseDouble(s.trim())))) {
                return;
            }
        } else {
            GiamDocKyThuat cto = (GiamDocKyThuat) gd;
            if (!promptUntilValid("Nhập phụ cấp công nghệ: ", s -> cto.setPhuCapCongNghe(Double.parseDouble(s.trim())))) {
                return;
            }
            if (!promptUntilValid("Nhập số dự án phụ trách: ", s -> cto.setSoDuAnPhuTrach(Integer.parseInt(s.trim())))) {
                return;
            }
        }

        try {
            management.themDS(gd);
            System.out.println("Thêm giám đốc thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi khi thêm vào danh sách: " + e.getMessage());
        }
    }

    private static boolean chonLoaiFileNhiPhan() throws Exception {
        System.out.print("Chọn định dạng (1: Nhị phân, 2: Văn bản): ");
        String loai = scanner.nextLine().trim();
        if ("1".equals(loai)) {
            return true;
        }
        if ("2".equals(loai)) {
            return false;
        }
        throw new Exception("Định dạng file phải là 1 (Nhị phân) hoặc 2 (Văn bản)!");
    }

    private static void menuNghiepVu(GiamDoc gd) {
        int chon = -1;
        do {
            System.out.println("\n--- NGHIỆP VỤ GIÁM ĐỐC: " + gd.getMaGiamDoc() + " - " + gd.getHoTen() + " ---");
            System.out.println("1. Xem thông tin chi tiết & danh sách nhân viên");
            System.out.println("2. Thêm nhân viên quản lý");
            System.out.println("3. Xóa nhân viên quản lý");
            System.out.println("4. Chủ trì cuộc họp");
            System.out.println("5. Giao việc cho nhân viên");
            System.out.println("6. Đánh giá nhân viên");
            System.out.println("7. Ký duyệt chi tiêu");
            System.out.println("8. Lập báo cáo");
            System.out.println("9. Ghi thông tin giám đốc ra file");
            System.out.println("10. Đọc thông tin giám đốc từ file");
            if (gd instanceof GiamDocTaiChinh) {
                System.out.println("11. Duyệt ngân sách");
                System.out.println("12. Phân bổ ngân sách");
            } else if (gd instanceof GiamDocKyThuat) {
                System.out.println("11. Duyệt hệ thống");
                System.out.println("12. Phân công dự án");
            }
            System.out.println("0. Quay lại menu chính");
            System.out.print("Chọn nghiệp vụ: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            try {
                chon = Integer.parseInt(scanner.nextLine().trim());
                switch (chon) {
                    case 1:
                        System.out.println(gd);
                        System.out.println("Danh sách nhân viên: " + gd.getDanhSachNhanVien());
                        break;
                    case 2:
                        System.out.print("Nhập mã/tên nhân viên cần thêm: ");
                        String tenThem = scanner.nextLine();
                        gd.themNhanVien(tenThem);
                        System.out.println("Đã thêm nhân viên: " + tenThem.trim());
                        break;
                    case 3:
                        System.out.print("Nhập mã/tên nhân viên cần xóa: ");
                        String tenXoa = scanner.nextLine();
                        if (gd.xoaNhanVien(tenXoa)) {
                            System.out.println("Đã xóa nhân viên: " + tenXoa.trim());
                        } else {
                            System.out.println("Không tìm thấy nhân viên: " + tenXoa.trim());
                        }
                        break;
                    case 4:
                        System.out.print("Nhập chủ đề cuộc họp: ");
                        String chuDeHop = scanner.nextLine();
                        gd.chuTriHop(chuDeHop);
                        break;
                    case 5:
                        System.out.print("Nhập mã/tên nhân viên được giao việc: ");
                        String nvGiao = scanner.nextLine();
                        System.out.print("Nhập nội dung công việc: ");
                        String viec = scanner.nextLine();
                        gd.giaoViec(nvGiao, viec);
                        break;
                    case 6:
                        System.out.print("Nhập mã/tên nhân viên cần đánh giá: ");
                        String nvDG = scanner.nextLine();
                        System.out.print("Nhập điểm đánh giá (0 - 10): ");
                        int diem = Integer.parseInt(scanner.nextLine().trim());
                        gd.danhGiaNhanVien(nvDG, diem);
                        break;
                    case 7:
                        System.out.print("Nhập giá trị cần ký duyệt: ");
                        double giaTriDuyet = Double.parseDouble(scanner.nextLine().trim());
                        if (gd.kyDuyet(giaTriDuyet)) {
                            System.out.println("Ký duyệt THÀNH CÔNG!");
                        } else {
                            System.out.println("Ký duyệt BỊ TỪ CHỐI (vượt hạn mức hoặc ngân sách)!");
                        }
                        break;
                    case 8:
                        System.out.println(gd.lapBaoCao());
                        break;
                    case 9:
                        System.out.print("Nhập tên file để ghi: ");
                        String fileGhi = scanner.nextLine();
                        gd.ghiFile(fileGhi, chonLoaiFileNhiPhan());
                        break;
                    case 10:
                        System.out.print("Nhập tên file để đọc: ");
                        String fileDoc = scanner.nextLine();
                        gd.docFile(fileDoc, chonLoaiFileNhiPhan());
                        break;
                    case 11:
                        if (gd instanceof GiamDocTaiChinh) {
                            GiamDocTaiChinh cfo = (GiamDocTaiChinh) gd;
                            System.out.print("Nhập số tiền ngân sách cần duyệt: ");
                            double soTienNS = Double.parseDouble(scanner.nextLine().trim());
                            if (cfo.duyetNganSach(soTienNS)) {
                                System.out.println("Ngân sách ĐƯỢC PHÊ DUYỆT!");
                            } else {
                                System.out.println("Ngân sách KHÔNG ĐƯỢC DUYỆT (vượt ngân sách quản lý)!");
                            }
                        } else if (gd instanceof GiamDocKyThuat) {
                            GiamDocKyThuat cto = (GiamDocKyThuat) gd;
                            System.out.print("Nhập tên hệ thống cần duyệt: ");
                            String tenHeThong = scanner.nextLine();
                            cto.duyetHeThong(tenHeThong);
                        } else {
                            System.out.println("Lựa chọn không hợp lệ!");
                        }
                        break;
                    case 12:
                        if (gd instanceof GiamDocTaiChinh) {
                            GiamDocTaiChinh cfo = (GiamDocTaiChinh) gd;
                            System.out.print("Nhập phòng ban phân bổ: ");
                            String phongBan = scanner.nextLine();
                            System.out.print("Nhập số tiền phân bổ: ");
                            double soTienPB = Double.parseDouble(scanner.nextLine().trim());
                            cfo.phanBoNganSach(phongBan, soTienPB);
                        } else if (gd instanceof GiamDocKyThuat) {
                            GiamDocKyThuat cto = (GiamDocKyThuat) gd;
                            System.out.print("Nhập tên dự án cần phân công: ");
                            String tenDuAn = scanner.nextLine();
                            cto.phanCongDuAn(tenDuAn);
                        } else {
                            System.out.println("Lựa chọn không hợp lệ!");
                        }
                        break;
                    case 0:
                        System.out.println("Quay lại menu chính.");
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
}
