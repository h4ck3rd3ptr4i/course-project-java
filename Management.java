import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Management implements IManagement {
    private List<GiamDoc> danhSach;

    public Management() {
        this.danhSach = new ArrayList<>();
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
        for (GiamDoc item : danhSach) {
            if (item.getMaGiamDoc().equalsIgnoreCase(gd.getMaGiamDoc())) {
                throw new Exception("Mã giám đốc '" + gd.getMaGiamDoc() + "' đã tồn tại!");
            }
        }
        danhSach.add(gd);
    }

    @Override
    public boolean xoaDS(String maGiamDoc) throws Exception {
        if (maGiamDoc == null || maGiamDoc.trim().isEmpty()) {
            throw new Exception("Vui lòng nhập mã giám đốc cần xóa!");
        }
        return danhSach.removeIf(gd -> gd.getMaGiamDoc().equalsIgnoreCase(maGiamDoc.trim()));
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

    // 1. Ghi danh sách đối tượng ra file nhị phân
    @Override
    public void ghiFileNhiPhan(String tenFile) throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(danhSach);
            System.out.println("Đã ghi danh sách ra file nhị phân: " + tenFile);
        }
    }

    // 2. Đọc danh sách đối tượng từ file nhị phân
    @Override
    @SuppressWarnings("unchecked")
    public void taiFileNhiPhan(String tenFile) throws Exception {
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new Exception("Không tìm thấy file nhị phân: " + tenFile);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            danhSach = (List<GiamDoc>) ois.readObject();
            System.out.println("Đã tải " + danhSach.size() + " đối tượng từ file nhị phân: " + tenFile);
        }
    }

    // 3. Ghi danh sách đối tượng ra file văn bản
    @Override
    public void ghiFileVanBan(String tenFile) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (GiamDoc gd : danhSach) {
                bw.write(gd.toStringFile());
                bw.newLine();
            }
            System.out.println("Đã ghi danh sách ra file văn bản: " + tenFile);
        }
    }

    // 4. Đọc danh sách đối tượng từ file văn bản
    @Override
    public void taiFileVanBan(String tenFile) throws Exception {
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new Exception("Không tìm thấy file văn bản: " + tenFile);
        }
        List<GiamDoc> dsTam = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    String loai = parts[0];
                    String ma = parts[1];
                    String ten = parts[2];
                    String chucVu = parts[3];
                    double luongCB = Double.parseDouble(parts[4]);
                    double phuCapHoacThuong = Double.parseDouble(parts[5]);

                    if ("CFO".equalsIgnoreCase(loai)) {
                        dsTam.add(new GiamDocTaiChinh(ma, ten, chucVu, luongCB, phuCapHoacThuong));
                    } else if ("CTO".equalsIgnoreCase(loai)) {
                        dsTam.add(new GiamDocKyThuat(ma, ten, chucVu, luongCB, phuCapHoacThuong));
                    }
                }
            }
        }
        this.danhSach = dsTam;
        System.out.println("Đã tải " + danhSach.size() + " đối tượng từ file văn bản: " + tenFile);
    }
}