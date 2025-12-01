public class LuasBidang {
    int luar, dalam;
    public LuasBidang(int luar, int dalam){
        this.luar=luar;
        this.dalam=dalam;
    }
    public int hitung(){
        return (luar*luar)-(dalam*dalam);
    }
    public static void main(String[] args){
        LuasBidang l=new LuasBidang(10,5);
        System.out.println("Luas hitam = "+l.hitung());
    }
}