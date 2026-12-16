import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();
    public boolean themSanPham(SanPham sp){
        //kiem tra doi tuong null
        if(sp == null){
            throw new IllegalArgumentException("Đối tượng dc k để trống");
        }
        //Validate trùng
        if(sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma SP k đc để trống");
        }
        //Kiểm tra số lượng 1 đến 200
        if(sp.getSoLuong() < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("Số lượng nằm trong khoảng 1 đến 200");
        }
        //Validate ma ton tai
        for(SanPham item: dsSanPham){
            if(item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma đã tồn tại" + sp.getMa());
            }
        }
        dsSanPham.add(sp);
        return true;
    }
}
