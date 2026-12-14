import java.util.*;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();

    public boolean themSp(SanPham sp) {
        // Validate san pham null
        if (sp == null) {
            throw new IllegalArgumentException("Doi tuong san pham k duoc null");
        }
        // Validate cac truong ko dc trong
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()) {
            throw new IllegalArgumentException("ma sp k duoc de trong");
        }
        // Validate ma da ton tai (Ko dc trung ma khi them)
        for (SanPham item : dsSanPham) {
            if (item.getMa().equals(sp.getMa())) {
                throw new IllegalArgumentException("ma da ton tai; " + sp.getMa());
            }
        }
        // Validate so luong: 1 den 200
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200) {
            throw new IllegalArgumentException("So luong nam trong khoang 1 den 200");
        }

        dsSanPham.add(sp);
        return true;
    }
}
