public class GiamDocTaiChinh extends GiamDoc {
    private double thuongTaiChinh;

    public GiamDocTaiChinh() {
        super();
    }

    public GiamDocTaiChinh(String maGiamDoc, String hoTen, String chucVu, double luongCoBan, double thuongTaiChinh) throws Exception {
        super(maGiamDoc, hoTen, chucVu, luongCoBan);
        setThuongTaiChinh(thuongTaiChinh);
    }

    public double getThuongTaiChinh() {
        return thuongTaiChinh;
    }

    public void setThuongTaiChinh(double thuongTaiChinh) throws Exception {
        if (thuongTaiChinh < 0) {
            throw new Exception("Thưởng tài chính không được âm!");
        }
        this.thuongTaiChinh = thuongTaiChinh;
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + thuongTaiChinh;
    }

    @Override
    public String toStringFile() {
        return "CFO;" + getMaGiamDoc() + ";" + getHoTen() + ";" + getChucVu() + ";" + getLuongCoBan() + ";" + thuongTaiChinh;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thưởng TC: %,.0f", thuongTaiChinh);
    }
}