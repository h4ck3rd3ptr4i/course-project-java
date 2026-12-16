public interface IAction {
    double tinhLuong();
    String toStringFile(); // Chuyển đối tượng thành dòng văn bản để lưu file text
    boolean kyDuyet(double giaTri) throws Exception;
    String lapBaoCao();
    void chuTriHop(String chuDe);
    void giaoViec(String maNV, String viec) throws Exception;
    void danhGiaNhanVien(String maNV, int diem) throws Exception;
    void ghiFile(String tenFile, boolean laNhiPhan) throws Exception;
    void docFile(String tenFile, boolean laNhiPhan) throws Exception;
}
