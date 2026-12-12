import java.io.Serializable;

public abstract class GiamDoc implements IAction, Serializable {
    private static final long serialVersionUID = 1L;
    private String maGiamDoc;
    private String hoTen;
    private String chucVu;
    private double luongCoBan;

    public GiamDoc() {
    }

    public GiamDoc(String maGiamDoc, String hoTen, String chucVu, double luongCoBan) throws Exception {
        setMaGiamDoc(maGiamDoc);
        setHoTen(hoTen);
        setChucVu(chucVu);
        setLuongCoBan(luongCoBan);
    }

    public String getMaGiamDoc() {
        return maGiamDoc;
    }

    public void setMaGiamDoc(String maGiamDoc) throws Exception {
        if (maGiamDoc == null || maGiamDoc.trim().isEmpty()) {
            throw new Exception("Mã giám đốc không được để trống!");
        }
        this.maGiamDoc = maGiamDoc.trim();
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) throws Exception {
        if (hoTen == null || hoTen.trim().isEmpty()) {
            throw new Exception("Họ tên không được để trống!");
        }
        this.hoTen = hoTen.trim();
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) throws Exception {
        if (chucVu == null || chucVu.trim().isEmpty()) {
            throw new Exception("Chức vụ không được để trống!");
        }
        this.chucVu = chucVu.trim();
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) throws Exception {
        if (luongCoBan < 0) {
            throw new Exception("Lương cơ bản không được âm!");
        }
        this.luongCoBan = luongCoBan;
    }

    @Override
    public abstract double tinhLuong();

    @Override
    public abstract String toStringFile();

    @Override
    public String toString() {
        return String.format("Mã: %-6s | Họ tên: %-20s | Chức vụ: %-20s | Lương CB: %,.0f | Tổng lương: %,.0f",
                maGiamDoc, hoTen, chucVu, luongCoBan, tinhLuong());
    }
}