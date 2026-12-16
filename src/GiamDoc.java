import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Objects;

public abstract class GiamDoc implements IAction, Serializable {
    private static final long serialVersionUID = 1L;
    private String maGiamDoc;
    private String hoTen;
    private String chucVu;
    private double luongCoBan;
    private int soNamKinhNghiem;
    private double hanMucPheDuyet;
    private ArrayList<String> danhSachNhanVien;

    public GiamDoc() {
        this.danhSachNhanVien = new ArrayList<>();
    }

    public GiamDoc(String ma, String ten, String cv, double luong,
                   int nam, double hanMuc) throws Exception {
        this.danhSachNhanVien = new ArrayList<>();
        setMaGiamDoc(ma);
        setHoTen(ten);
        setChucVu(cv);
        setLuongCoBan(luong);
        setSoNamKinhNghiem(nam);
        setHanMucPheDuyet(hanMuc);
    }

    /** Kiểm tra chuỗi đầu vào không được rỗng và không chứa ký tự phân tách file. */
    protected static String validateNotEmpty(String value, String errorMessage) throws Exception {
        if (value == null || value.trim().isEmpty()) {
            throw new Exception(errorMessage);
        }
        return value.trim();
    }

    /** Kiểm tra chuỗi dữ liệu không chứa ký tự phân cách trong file văn bản. */
    protected static String validateTextField(String value, String emptyMessage, String fieldLabel) throws Exception {
        String trimmed = validateNotEmpty(value, emptyMessage);
        if (trimmed.contains(";") || trimmed.contains("|")) {
            throw new Exception(fieldLabel + " không được chứa ký tự ';' hoặc '|'!");
        }
        return trimmed;
    }

    /** Kiểm tra giá trị số thực hữu hạn và không âm. */
    protected static double validateNonNegative(double value, String errorMessage) throws Exception {
        if (!Double.isFinite(value) || value < 0) {
            throw new Exception(errorMessage);
        }
        return value;
    }

    /** Kiểm tra giá trị số thực hữu hạn và lớn hơn 0. */
    protected static double validatePositive(double value, String errorMessage) throws Exception {
        if (!Double.isFinite(value) || value <= 0) {
            throw new Exception(errorMessage);
        }
        return value;
    }

    public String getMaGiamDoc() {
        return maGiamDoc;
    }

    public void setMaGiamDoc(String maGiamDoc) throws Exception {
        String ma = validateTextField(maGiamDoc, "Mã giám đốc không được để trống!", "Mã giám đốc");
        if (!ma.matches("^[A-Za-z0-9_-]+$")) {
            throw new Exception("Mã giám đốc chỉ được gồm chữ cái không dấu, số, '-' hoặc '_' (không khoảng trắng)!");
        }
        this.maGiamDoc = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) throws Exception {
        String ten = validateTextField(hoTen, "Họ tên không được để trống!", "Họ tên");
        if (!ten.matches("^[\\p{L}\\s'.-]+$") || !ten.matches(".*\\p{L}.*")) {
            throw new Exception("Họ tên chỉ được chứa chữ cái, khoảng trắng và dấu (., -, ')!");
        }
        this.hoTen = ten;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) throws Exception {
        String cv = validateTextField(chucVu, "Chức vụ không được để trống!", "Chức vụ");
        if (!cv.matches(".*\\p{L}.*")) {
            throw new Exception("Chức vụ phải chứa ít nhất một chữ cái!");
        }
        this.chucVu = cv;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) throws Exception {
        this.luongCoBan = validatePositive(luongCoBan, "Lương cơ bản phải là số hợp lệ và lớn hơn 0!");
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public void setSoNamKinhNghiem(int soNamKinhNghiem) throws Exception {
        if (soNamKinhNghiem < 0 || soNamKinhNghiem > 80) {
            throw new Exception("Số năm kinh nghiệm phải từ 0 đến 80!");
        }
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public double getHanMucPheDuyet() {
        return hanMucPheDuyet;
    }

    public void setHanMucPheDuyet(double hanMucPheDuyet) throws Exception {
        this.hanMucPheDuyet = validateNonNegative(hanMucPheDuyet, "Hạn mức phê duyệt phải là số không âm hợp lệ!");
    }

    public ArrayList<String> getDanhSachNhanVien() {
        return danhSachNhanVien;
    }

    public void setDanhSachNhanVien(ArrayList<String> danhSachNhanVien) throws Exception {
        if (danhSachNhanVien == null) {
            throw new Exception("Danh sách nhân viên không được null!");
        }
        ArrayList<String> dsMoi = new ArrayList<>();
        for (String nv : danhSachNhanVien) {
            String tenHopLe = validateTextField(nv, "Mã/tên nhân viên trong danh sách không được để trống!", "Nhân viên");
            if (!containsEmployee(dsMoi, tenHopLe)) {
                dsMoi.add(tenHopLe);
            }
        }
        this.danhSachNhanVien = dsMoi;
    }

    /** Kiểm tra tính hợp lệ toàn bộ dữ liệu của đối tượng trước khi thêm vào danh sách quản lý. */
    void validateData() throws Exception {
        setMaGiamDoc(maGiamDoc);
        setHoTen(hoTen);
        setChucVu(chucVu);
        setLuongCoBan(luongCoBan);
        setSoNamKinhNghiem(soNamKinhNghiem);
        setHanMucPheDuyet(hanMucPheDuyet);
        setDanhSachNhanVien(danhSachNhanVien);
    }

    private static boolean containsEmployee(ArrayList<String> ds, String maNV) {
        for (String nv : ds) {
            if (nv.equalsIgnoreCase(maNV)) {
                return true;
            }
        }
        return false;
    }

    public void themNhanVien(String maNV) throws Exception {
        String nv = validateTextField(maNV, "Mã/tên nhân viên không được để trống!", "Nhân viên");
        if (containsEmployee(danhSachNhanVien, nv)) {
            throw new Exception("Nhân viên '" + nv + "' đã tồn tại trong danh sách!");
        }
        danhSachNhanVien.add(nv);
    }

    public boolean xoaNhanVien(String maNV) {
        if (maNV == null || maNV.trim().isEmpty()) {
            return false;
        }
        String target = maNV.trim();
        return danhSachNhanVien.removeIf(nv -> nv.equalsIgnoreCase(target));
    }

    @Override
    public void chuTriHop(String chuDe) {
        String noiDung = (chuDe == null || chuDe.trim().isEmpty()) ? "Họp định kỳ" : chuDe.trim();
        System.out.println(chucVu + " " + hoTen + " chủ trì cuộc họp: " + noiDung);
    }

    @Override
    public void giaoViec(String maNV, String viec) throws Exception {
        String tenNV = validateNotEmpty(maNV, "Mã/tên nhân viên không được để trống!");
        String noiDung = validateNotEmpty(viec, "Nội dung công việc không được để trống!");
        if (!containsEmployee(danhSachNhanVien, tenNV)) {
            throw new Exception("Nhân viên '" + tenNV + "' chưa thuộc danh sách quản lý!");
        }
        System.out.println(chucVu + " " + hoTen + " giao việc cho " + tenNV + ": " + noiDung);
    }

    @Override
    public void danhGiaNhanVien(String maNV, int diem) throws Exception {
        String tenNV = validateNotEmpty(maNV, "Mã/tên nhân viên không được để trống!");
        if (!containsEmployee(danhSachNhanVien, tenNV)) {
            throw new Exception("Nhân viên '" + tenNV + "' chưa thuộc danh sách quản lý!");
        }
        if (diem < 0 || diem > 10) {
            throw new Exception("Điểm đánh giá phải từ 0 đến 10!");
        }
        System.out.println(chucVu + " " + hoTen + " đánh giá nhân viên " + tenNV + ": " + diem + "/10");
    }

    @Override
    public void ghiFile(String tenFile, boolean laNhiPhan) throws Exception {
        String path = validateNotEmpty(tenFile, "Tên file không được để trống!");
        validateData();
        if (laNhiPhan) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
                oos.writeObject(this);
            }
            System.out.println("Đã ghi thông tin giám đốc ra file nhị phân: " + path);
        } else {
            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {
                bw.write(toStringFile());
                bw.newLine();
            }
            System.out.println("Đã ghi thông tin giám đốc ra file văn bản: " + path);
        }
    }

    @Override
    public void docFile(String tenFile, boolean laNhiPhan) throws Exception {
        String path = validateNotEmpty(tenFile, "Tên file không được để trống!");
        File file = new File(path);
        if (!file.exists()) {
            throw new Exception("Không tìm thấy file: " + path);
        }
        GiamDoc loaded;
        if (laNhiPhan) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                loaded = extractSingleGiamDoc(ois.readObject());
            }
        } else {
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
                String line;
                String firstLine = null;
                while ((line = br.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        firstLine = line;
                        break;
                    }
                }
                if (firstLine == null) {
                    throw new Exception("File văn bản trống: " + path);
                }
                loaded = fromStringFile(firstLine);
            }
        }
        if (!this.getClass().equals(loaded.getClass())) {
            throw new Exception("Loại giám đốc trong file không khớp với đối tượng hiện tại!");
        }
        copyFrom(loaded);
        System.out.println("Đã đọc thông tin giám đốc từ file: " + path);
    }

    private GiamDoc extractSingleGiamDoc(Object obj) throws Exception {
        if (obj instanceof GiamDoc) {
            return (GiamDoc) obj;
        }
        if (obj instanceof ArrayList<?>) {
            GiamDoc firstCompatible = null;
            for (Object item : (ArrayList<?>) obj) {
                if (this.getClass().isInstance(item)) {
                    GiamDoc candidate = (GiamDoc) item;
                    if (maGiamDoc != null && maGiamDoc.equalsIgnoreCase(candidate.getMaGiamDoc())) {
                        return candidate;
                    }
                    if (firstCompatible == null) {
                        firstCompatible = candidate;
                    }
                }
            }
            if (firstCompatible != null) {
                return firstCompatible;
            }
        }
        throw new Exception("Dữ liệu trong file nhị phân không tương thích với loại giám đốc hiện tại!");
    }

    /** Sao chép toàn bộ trạng thái đã kiểm tra hợp lệ từ một đối tượng cùng lớp. */
    protected void copyFrom(GiamDoc other) throws Exception {
        setMaGiamDoc(other.getMaGiamDoc());
        setHoTen(other.getHoTen());
        setChucVu(other.getChucVu());
        setLuongCoBan(other.getLuongCoBan());
        setSoNamKinhNghiem(other.getSoNamKinhNghiem());
        setHanMucPheDuyet(other.getHanMucPheDuyet());
        setDanhSachNhanVien(other.getDanhSachNhanVien());
    }

    /** Phân tích một dòng văn bản thành đối tượng GiamDoc tương ứng. */
    static GiamDoc fromStringFile(String line) throws Exception {
        String[] parts = line.split(";", -1);
        if (parts.length < 9) {
            throw new Exception("Dòng dữ liệu không đúng định dạng: " + line);
        }
        String loai = parts[0].trim();
        String ma = parts[1];
        String ten = parts[2];
        String cv = parts[3];
        double luongCB = Double.parseDouble(parts[4].trim());
        int nam = Integer.parseInt(parts[5].trim());
        double hanMuc = Double.parseDouble(parts[6].trim());

        GiamDoc gd;
        if ("CFO".equalsIgnoreCase(loai)) {
            double thuong = Double.parseDouble(parts[7].trim());
            double nganSach = Double.parseDouble(parts[8].trim());
            gd = new GiamDocTaiChinh(ma, ten, cv, luongCB, nam, hanMuc, thuong, nganSach);
        } else if ("CTO".equalsIgnoreCase(loai)) {
            double phuCap = Double.parseDouble(parts[7].trim());
            int soDuAn = Integer.parseInt(parts[8].trim());
            gd = new GiamDocKyThuat(ma, ten, cv, luongCB, nam, hanMuc, phuCap, soDuAn);
        } else {
            throw new Exception("Loại giám đốc không hợp lệ trong file: " + loai);
        }

        if (parts.length >= 10 && !parts[9].trim().isEmpty()) {
            String[] nhanViens = parts[9].split("\\|");
            for (String nv : nhanViens) {
                if (!nv.trim().isEmpty()) {
                    gd.themNhanVien(nv);
                }
            }
        }
        return gd;
    }

    /** Tính thưởng thâm niên dựa trên 5% lương cơ bản cho mỗi năm kinh nghiệm. */
    protected double tinhThuongThamNien() {
        return luongCoBan * 0.05 * soNamKinhNghiem;
    }

    /** Tạo dòng dữ liệu văn bản gồm các thuộc tính chung và thuộc tính riêng của lớp con. */
    protected String buildFileRecord(String loai, String specificFields) {
        return String.join(";",
                loai,
                Objects.toString(maGiamDoc, ""),
                Objects.toString(hoTen, ""),
                Objects.toString(chucVu, ""),
                String.valueOf(luongCoBan),
                String.valueOf(soNamKinhNghiem),
                String.valueOf(hanMucPheDuyet),
                specificFields,
                String.join("|", danhSachNhanVien));
    }

    @Override
    public abstract double tinhLuong();

    @Override
    public abstract String toStringFile();

    @Override
    public abstract boolean kyDuyet(double giaTri) throws Exception;

    @Override
    public abstract String lapBaoCao();

    @Override
    public String toString() {
        return String.format(
                "Mã: %-6s | Họ tên: %-18s | Chức vụ: %-15s | Kinh nghiệm: %2d năm | Hạn mức: %,.0f | Lương CB: %,.0f | Thưởng TN: %,.0f | Tổng lương: %,.0f | NV: %d",
                maGiamDoc, hoTen, chucVu, soNamKinhNghiem, hanMucPheDuyet,
                luongCoBan, tinhThuongThamNien(), tinhLuong(), danhSachNhanVien.size());
    }
}
