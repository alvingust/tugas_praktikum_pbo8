public class Perpangkat {
    public static long pangkat(int a, int b){
        long h=1;
        for(int i=0;i<b;i++) h*=a;
        return h;
    }
    public static void main(String[] args){
        System.out.println("2^5 = "+pangkat(2,5));
    }
}