public class TinhTongSoLe {
    public int tinhTong(int a,int b){
        //Kiem tra diem bat dau va ket thuc
        if(a<1 ||b>500||a>b){
            throw new IllegalArgumentException("Khoảng hợp lệ từ 1 đến 500");
        }
        int tong = 0;
        for(int i = a; i<=b;i++){
            if(i%2!=0){
                tong+=i;
            }
        }
        return tong;
    }
}
