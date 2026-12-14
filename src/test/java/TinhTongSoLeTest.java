import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe tinhTongSoLe;

    @BeforeEach
    public void setUp() {
        tinhTongSoLe = new TinhTongSoLe();
    }

    // Bien HL: 1, 2, 499, 500
    @Test
    public void HL_bien1() {
        assertEquals(62500, tinhTongSoLe.tinhTong(1, 500));
    }
    @Test
    public void HL_bien2() {
        assertEquals(62499, tinhTongSoLe.tinhTong(2, 500));
    }
    @Test
    public void HL_bien499() {
        assertEquals(62496, tinhTongSoLe.tinhTong(5, 499));
    }
    @Test
    public void HL_bien500() {
        assertEquals(62475, tinhTongSoLe.tinhTong(10, 500));
    }

    // Bien KHL: 0, 501
    @Test
    public void KHL_bien0() {
        assertThrows(IllegalArgumentException.class, ()-> tinhTongSoLe.tinhTong(0, 500));
    }
    @Test
    public void KHL_bien501() {
        assertThrows(IllegalArgumentException.class, ()-> tinhTongSoLe.tinhTong(4, 501));
    }

    // EP HL: 250
    @Test
    public void HL_EP250() {
        assertEquals(15621, tinhTongSoLe.tinhTong(5, 250));
    }

    // EP KHL: 1000
    @Test
    public void KHL_EP1000() {
        assertThrows(IllegalArgumentException.class, ()-> tinhTongSoLe.tinhTong(100, 1000));
    }

}