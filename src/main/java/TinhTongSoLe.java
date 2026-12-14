public class TinhTongSoLe {
    public int tinhTong(int a, int b) {
        if(a < 1 || b > 500) {
            throw new IllegalArgumentException("Phai nam trong khoang tu 1 - 500");
        }
        int tong = 0;
        for(int i = a; i<= b; i++) {
            if(i % 2 != 0) {
                tong += i;
            }
        }
        return tong;
    }
}