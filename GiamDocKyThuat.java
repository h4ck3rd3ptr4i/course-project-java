public class GiamDocKyThuat extends GiamDoc {
    private double phuCapCongNghe;

    public GiamDocKyThuat() {
        super();
    }

    public GiamDocKyThuat(String maGiamDoc, String hoTen, String chucVu, double luongCoBan, double phuCapCongNghe) throws Exception {
        super(maGiamDoc, hoTen, chucVu, luongCoBan);
        setPhuCapCongNghe(phuCapCongNghe);
    }

    public double getPhuCapCongNghe() {
        return phuCapCongNghe;
    }

    public void setPhuCapCongNghe(double phuCapCongNghe) throws Exception {
        if (phuCapCongNghe < 0) {
            throw new Exception("Phụ cấp công nghệ không được âm!");
        }
        this.phuCapCongNghe = phuCapCongNghe;
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + phuCapCongNghe;
    }

    @Override
    public String toStringFile() {
        return "CTO;" + getMaGiamDoc() + ";" + getHoTen() + ";" + getChucVu() + ";" + getLuongCoBan() + ";" + phuCapCongNghe;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Phụ cấp CN: %,.0f", phuCapCongNghe);
    }
}