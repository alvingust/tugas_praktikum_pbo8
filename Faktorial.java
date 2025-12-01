public class Faktorial {
    public static long hitung(int n){
        long f=1;
        for(int i=1;i<=n;i++) f*=i;
        return f;
    }
    public static void main(String[] args){
        System.out.println("Faktorial 5 = "+hitung(5));
    }
}