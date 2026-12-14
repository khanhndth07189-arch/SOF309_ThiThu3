import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService service;

    @BeforeEach
    void setUp() {
        service = new SanPhamService();
    }

    // Bien HL: 1,2, 199, 200
    @Test
    public void HL_bien1() {
        SanPham sp = new SanPham("Sp001", "Keo", 2000, 1000, 1, "Banh");
        assertTrue(service.themSp(sp));
    }

    @Test
    public void HL_bien2() {
        SanPham sp = new SanPham("Sp002", "Keo", 2000, 1000, 2, "Banh");
        assertTrue(service.themSp(sp));
    }

    @Test
    public void HL_bien199() {
        SanPham sp = new SanPham("Sp003", "Keo", 2000, 1000, 199, "Banh");
        assertTrue(service.themSp(sp));
    }

    @Test
    public void HL_bien200() {
        SanPham sp = new SanPham("Sp004", "Keo", 2000, 1000, 200, "Banh");
        assertTrue(service.themSp(sp));
    }

    // Bien KHL: 0, 201
    @Test
    public void KHL_bien0() {
        SanPham sp = new SanPham("Sp005", "Keo", 2000, 1000, 0, "Banh");
        assertThrows(IllegalArgumentException.class, () -> service.themSp(sp));
    }
    @Test
    public void KHL_bien201() {
        SanPham sp = new SanPham("Sp005", "Keo", 2000, 1000, 201, "Banh");
        assertThrows(IllegalArgumentException.class, () -> service.themSp(sp));
    }

    // Validate ma da ton tai
    @Test
    public void KHL_maTonTai() {
        SanPham sp1 = new SanPham("Sp006", "Keo", 2000, 1000, 5, "Banh");
        assertTrue(service.themSp(sp1));
        SanPham sp2 = new SanPham("Sp006", "Keo", 2000, 1000, 6, "Banh");
        assertThrows(IllegalArgumentException.class, () -> service.themSp(sp2));
    }
}