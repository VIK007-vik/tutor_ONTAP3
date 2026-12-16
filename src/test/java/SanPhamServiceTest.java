import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;
    @BeforeEach
    public void setUp(){
        sanPhamService = new SanPhamService();
    }
    //HL 1,2,199,200
    //KHL 0,201
    @Test
    public void HL_bien1(){
        SanPham sanPham = new SanPham("SP001",2030,50000,1,"PC");
        assertTrue(sanPhamService.themSanPham(sanPham));
    }
    @Test
    public void HL_bien2(){
        SanPham sanPham = new SanPham("SP002",2030,50000,2,"PC");
        assertTrue(sanPhamService.themSanPham(sanPham));
    }
    @Test
    public void HL_bien199(){
        SanPham sanPham = new SanPham("SP199",2030,50000,199,"PC");
        assertTrue(sanPhamService.themSanPham(sanPham));
    }
    @Test
    public void HL_bien200(){
        SanPham sanPham = new SanPham("SP200",2030,50000,200,"PC");
        assertTrue(sanPhamService.themSanPham(sanPham));
    }
    @Test
    public void KHL_bien0() {
        SanPham sanPham = new SanPham("SP005", 2030, 50000, 0, "PC");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSanPham(sanPham));
    }
    //Validate ma ton tai
    @Test
    public void maTonTai() {
        SanPham sanPham = new SanPham("SP006", 2030, 50000, 1, "PC");
        assertTrue(sanPhamService.themSanPham(sanPham));
        SanPham sanPham1 = new SanPham("SP006", 2030, 50000, 5, "PC");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSanPham(sanPham1));
    }
}