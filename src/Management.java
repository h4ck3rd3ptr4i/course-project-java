import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;

public class Management implements IManagement {
    private ArrayList<GiamDoc> danhSach;

    public Management() {
        this.danhSach = new ArrayList<>();
    }

    private static GiamDoc findById(ArrayList<GiamDoc> ds, String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            return null;
        }
        String target = ma.trim();
        for (GiamDoc gd : ds) {
            if (gd.getMaGiamDoc() != null && gd.getMaGiamDoc().equalsIgnoreCase(target)) {
                return gd;
            }
        }
        return null;
    }

    private static String validateFileName(String tenFile) throws Exception {
        if (tenFile == null || tenFile.trim().isEmpty()) {
            throw new Exception("Tên file không được để trống!");
        }
        return tenFile.trim();
    }

    @Override
    public void taoDS() {
        danhSach.clear();
        System.out.println("Đã khởi tạo danh sách mới (trống).");
    }

    @Override
    public void themDS(GiamDoc gd) throws Exception {
        if (gd == null) {
            throw new Exception("Đối tượng giám đốc không hợp lệ!");
        }
        gd.validateData();
        if (findById(danhSach, gd.getMaGiamDoc()) != null) {
            throw new Exception("Mã giám đốc '" + gd.getMaGiamDoc() + "' đã tồn tại!");
        }
        danhSach.add(gd);
    }

    @Override
    public boolean xoaDS(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            return false;
        }
        String target = ma.trim();
        return danhSach.removeIf(gd -> gd.getMaGiamDoc() != null && gd.getMaGiamDoc().equalsIgnoreCase(target));
    }

    @Override
    public void inDS() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách giám đốc hiện đang trống.");
            return;
        }
        System.out.println("=== DANH SÁCH GIÁM ĐỐC ===");
        for (GiamDoc gd : danhSach) {
            System.out.println(gd.toString());
        }
    }

    @Override
    public GiamDoc timKiemTheoMa(String ma) {
        return findById(danhSach, ma);
    }

    @Override
    public void sapXepTheoLuong() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách giám đốc hiện đang trống.");
            return;
        }
        danhSach.sort(Comparator.comparingDouble(GiamDoc::tinhLuong).reversed());
        System.out.println("Đã sắp xếp danh sách theo tổng lương giảm dần.");
    }

    @Override
    public double tongLuong() {
        double tong = 0;
        for (GiamDoc gd : danhSach) {
            tong += gd.tinhLuong();
        }
        return tong;
    }

    // 1. Ghi danh sách đối tượng ra file nhị phân
    @Override
    public void ghiFileNhiPhan(String tenFile) throws Exception {
        String path = validateFileName(tenFile);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(danhSach);
            System.out.println("Đã ghi danh sách ra file nhị phân: " + path);
        }
    }

    // 2. Đọc danh sách đối tượng từ file nhị phân
    @Override
    public void taiFileNhiPhan(String tenFile) throws Exception {
        String path = validateFileName(tenFile);
        File file = new File(path);
        if (!file.exists()) {
            throw new Exception("Không tìm thấy file nhị phân: " + path);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (!(obj instanceof ArrayList<?>)) {
                throw new Exception("Dữ liệu trong file nhị phân không đúng định dạng!");
            }
            ArrayList<GiamDoc> dsTam = new ArrayList<>();
            for (Object item : (ArrayList<?>) obj) {
                if (!(item instanceof GiamDoc)) {
                    throw new Exception("Phần tử trong file nhị phân không hợp lệ!");
                }
                GiamDoc gd = (GiamDoc) item;
                gd.validateData();
                if (findById(dsTam, gd.getMaGiamDoc()) != null) {
                    throw new Exception("Trùng mã giám đốc trong file nhị phân: " + gd.getMaGiamDoc());
                }
                dsTam.add(gd);
            }
            this.danhSach = dsTam;
            System.out.println("Đã tải " + danhSach.size() + " đối tượng từ file nhị phân: " + path);
        }
    }

    // 3. Ghi danh sách đối tượng ra file văn bản
    @Override
    public void ghiFileVanBan(String tenFile) throws Exception {
        String path = validateFileName(tenFile);
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {
            for (GiamDoc gd : danhSach) {
                bw.write(gd.toStringFile());
                bw.newLine();
            }
            System.out.println("Đã ghi danh sách ra file văn bản: " + path);
        }
    }

    // 4. Đọc danh sách đối tượng từ file văn bản
    @Override
    public void taiFileVanBan(String tenFile) throws Exception {
        String path = validateFileName(tenFile);
        File file = new File(path);
        if (!file.exists()) {
            throw new Exception("Không tìm thấy file văn bản: " + path);
        }
        ArrayList<GiamDoc> dsTam = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                GiamDoc gd = GiamDoc.fromStringFile(line);
                if (findById(dsTam, gd.getMaGiamDoc()) != null) {
                    throw new Exception("Trùng mã giám đốc trong file văn bản: " + gd.getMaGiamDoc());
                }
                dsTam.add(gd);
            }
        }
        this.danhSach = dsTam;
        System.out.println("Đã tải " + danhSach.size() + " đối tượng từ file văn bản: " + path);
    }
}
