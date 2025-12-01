public class Kasir {
    double harga, jumlah, diskon;

    public Kasir(double harga){
        this(harga,1,0);
    }
    public Kasir(double harga, double jumlah){
        this(harga,jumlah,0);
    }
    public Kasir(double harga, double jumlah, double diskon){
        this.harga=harga;
        this.jumlah=jumlah;
        this.diskon=diskon;
    }
    public double total(){
        return (harga*jumlah) - diskon;
    }
    public static void main(String[] args){
        Kasir k=new Kasir(10000,2,1000);
        System.out.println("Total = "+k.total());
    }
}