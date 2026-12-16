public class GiamDocTaiChinh extends GiamDoc {
    private static final long serialVersionUID = 1L;
    private double thuongTaiChinh;
    private double nganSachQuanLy;

    public GiamDocTaiChinh() {
        super();
    }

    public GiamDocTaiChinh(String ma, String ten, String cv, double luong,
                           int nam, double hanMuc,
                           double thuong, double nganSach) throws Exception {
        super(ma, ten, cv, luong, nam, hanMuc);
        setThuongTaiChinh(thuong);
        setNganSachQuanLy(nganSach);
    }

    public double getThuongTaiChinh() {
        return thuongTaiChinh;
    }

    public void setThuongTaiChinh(double thuongTaiChinh) throws Exception {
        this.thuongTaiChinh = validateNonNegative(thuongTaiChinh, "Thưởng tài chính phải là số không âm hợp lệ!");
    }

    public double getNganSachQuanLy() {
        return nganSachQuanLy;
    }

    public void setNganSachQuanLy(double nganSachQuanLy) throws Exception {
        this.nganSachQuanLy = validateNonNegative(nganSachQuanLy, "Ngân sách quản lý phải là số không âm hợp lệ!");
    }

    @Override
    void validateData() throws Exception {
        super.validateData();
        setThuongTaiChinh(thuongTaiChinh);
        setNganSachQuanLy(nganSachQuanLy);
    }

    @Override
    protected void copyFrom(GiamDoc other) throws Exception {
        super.copyFrom(other);
        if (other instanceof GiamDocTaiChinh) {
            GiamDocTaiChinh cfo = (GiamDocTaiChinh) other;
            setThuongTaiChinh(cfo.getThuongTaiChinh());
            setNganSachQuanLy(cfo.getNganSachQuanLy());
        }
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + tinhThuongThamNien() + thuongTaiChinh;
    }

    @Override
    public String toStringFile() {
        return buildFileRecord("CFO", thuongTaiChinh + ";" + nganSachQuanLy);
    }

    @Override
    public boolean kyDuyet(double giaTri) throws Exception {
        validatePositive(giaTri, "Giá trị ký duyệt phải lớn hơn 0!");
        return giaTri <= getHanMucPheDuyet() && giaTri <= nganSachQuanLy;
    }

    @Override
    public String lapBaoCao() {
        return String.format(
                "[BÁO CÁO TÀI CHÍNH] %s - %s (%s) | Kinh nghiệm: %d năm | Nhân viên: %d | Hạn mức duyệt: %,.0f | Ngân sách QL: %,.0f | Tổng lương: %,.0f",
                getMaGiamDoc(), getHoTen(), getChucVu(), getSoNamKinhNghiem(),
                getDanhSachNhanVien().size(), getHanMucPheDuyet(), nganSachQuanLy, tinhLuong());
    }

    public boolean duyetNganSach(double soTien) throws Exception {
        validatePositive(soTien, "Số tiền ngân sách cần duyệt phải lớn hơn 0!");
        return soTien <= nganSachQuanLy;
    }

    public void phanBoNganSach(String phongBan, double soTien) throws Exception {
        String tenPhongBan = validateNotEmpty(phongBan, "Tên phòng ban không được để trống!");
        validatePositive(soTien, "Số tiền phân bổ phải lớn hơn 0!");
        if (soTien > nganSachQuanLy) {
            throw new Exception("Số tiền phân bổ vượt quá ngân sách quản lý hiện tại!");
        }
        nganSachQuanLy -= soTien;
        System.out.printf("Đã phân bổ %,.0f cho phòng ban '%s'. Ngân sách còn lại: %,.0f%n",
                soTien, tenPhongBan, nganSachQuanLy);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thưởng TC: %,.0f | Ngân sách QL: %,.0f",
                thuongTaiChinh, nganSachQuanLy);
    }
}
