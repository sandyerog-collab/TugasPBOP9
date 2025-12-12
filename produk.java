
package tugas9;

public class produk {
    String judul;
    String penulis;
    
    produk(String judul,String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
}

class komik extends produk{
    int jumlahHalaman;

    public komik(String judul, String penulis,int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    
    public void getinfoproduk(){
        System.out.println("judul komik : " + judul);
        System.out.println("penulis komik : " + penulis);
        System.out.println("jumlah halaman : " + jumlahHalaman);
    }

}

class game extends produk{
    int waktu;
    
    public game(String judul, String penulis,int waktu) {
        super(judul, penulis);
        this.waktu = waktu;
    }
     public void getinfoproduk(){
        System.out.println("judul game : " + judul);
        System.out.println("pembuat game : " + penulis);
        System.out.println("waktu main : " + waktu + " jam ");
    }

}