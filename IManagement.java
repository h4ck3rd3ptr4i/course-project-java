public interface IManagement {
    void taoDS();
    void themDS(GiamDoc gd) throws Exception;
    boolean xoaDS(String maGiamDoc) throws Exception;
    void inDS();
    void ghiFileNhiPhan(String tenFile) throws Exception;
    void taiFileNhiPhan(String tenFile) throws Exception;
    void ghiFileVanBan(String tenFile) throws Exception;
    void taiFileVanBan(String tenFile) throws Exception;
}