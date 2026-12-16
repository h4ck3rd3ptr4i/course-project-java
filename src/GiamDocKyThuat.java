public class GiamDocKyThuat extends GiamDoc {
    private static final long serialVersionUID = 1L;
    private double phuCapCongNghe;
    private int soDuAnPhuTrach;

    public GiamDocKyThuat() {
        super();
    }

    public GiamDocKyThuat(String ma, String ten, String cv, double luong,
                          int nam, double hanMuc,
                          double phuCap, int soDuAn) throws Exception {
        super(ma, ten, cv, luong, nam, hanMuc);
        setPhuCapCongNghe(phuCap);
        setSoDuAnPhuTrach(soDuAn);
    }

    public double getPhuCapCongNghe() {
        return phuCapCongNghe;
    }

    public void setPhuCapCongNghe(double phuCapCongNghe) throws Exception {
        this.phuCapCongNghe = validateNonNegative(phuCapCongNghe, "Phụ cấp công nghệ phải là số không âm hợp lệ!");
    }

    public int getSoDuAnPhuTrach() {
        return soDuAnPhuTrach;
    }

    public void setSoDuAnPhuTrach(int soDuAnPhuTrach) throws Exception {
        if (soDuAnPhuTrach < 0) {
            throw new Exception("Số dự án phụ trách không được âm!");
        }
        this.soDuAnPhuTrach = soDuAnPhuTrach;
    }

    @Override
    void validateData() throws Exception {
        super.validateData();
        setPhuCapCongNghe(phuCapCongNghe);
        setSoDuAnPhuTrach(soDuAnPhuTrach);
    }

    @Override
    protected void copyFrom(GiamDoc other) throws Exception {
        super.copyFrom(other);
        if (other instanceof GiamDocKyThuat) {
            GiamDocKyThuat cto = (GiamDocKyThuat) other;
            setPhuCapCongNghe(cto.getPhuCapCongNghe());
            setSoDuAnPhuTrach(cto.getSoDuAnPhuTrach());
        }
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + tinhThuongThamNien() + phuCapCongNghe;
    }

    @Override
    public String toStringFile() {
        return buildFileRecord("CTO", phuCapCongNghe + ";" + soDuAnPhuTrach);
    }

    @Override
    public boolean kyDuyet(double giaTri) throws Exception {
        validatePositive(giaTri, "Giá trị ký duyệt phải lớn hơn 0!");
        return giaTri <= getHanMucPheDuyet();
    }

    @Override
    public String lapBaoCao() {
        return String.format(
                "[BÁO CÁO KỸ THUẬT] %s - %s (%s) | Kinh nghiệm: %d năm | Nhân viên: %d | Hạn mức duyệt: %,.0f | Dự án phụ trách: %d | Tổng lương: %,.0f",
                getMaGiamDoc(), getHoTen(), getChucVu(), getSoNamKinhNghiem(),
                getDanhSachNhanVien().size(), getHanMucPheDuyet(), soDuAnPhuTrach, tinhLuong());
    }

    public void duyetHeThong(String tenHeThong) throws Exception {
        String heThong = validateNotEmpty(tenHeThong, "Tên hệ thống không được để trống!");
        System.out.println("Giám đốc kỹ thuật " + getHoTen() + " đã phê duyệt hệ thống: " + heThong);
    }

    public void phanCongDuAn(String tenDuAn) throws Exception {
        String duAn = validateNotEmpty(tenDuAn, "Tên dự án không được để trống!");
        soDuAnPhuTrach++;
        System.out.println("Giám đốc kỹ thuật " + getHoTen() + " đã phân công và tiếp nhận dự án: "
                + duAn + " (Tổng dự án phụ trách: " + soDuAnPhuTrach + ")");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Phụ cấp CN: %,.0f | Số dự án: %d",
                phuCapCongNghe, soDuAnPhuTrach);
    }
}
