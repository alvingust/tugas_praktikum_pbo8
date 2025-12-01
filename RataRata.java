public class RataRata {
    int[] data;
    public RataRata(int... d){
        this.data=d;
    }
    public double hitung(){
        int sum=0;
        for(int x:data) sum+=x;
        return (double)sum/data.length;
    }
    public static void main(String[] args){
        RataRata r=new RataRata(10,20,30);
        System.out.println("Rata-rata = "+r.hitung());
    }
}