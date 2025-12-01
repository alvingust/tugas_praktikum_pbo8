public class Biner {
    public static String toBinary(int n){
        return Integer.toBinaryString(n);
    }
    public static void main(String[] args){
        System.out.println("10 dalam biner = "+toBinary(10));
    }
}