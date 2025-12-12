
package tugas9;

public class produkMain {
    public static void main(String[] args) {
        produk p = new produk("ep ep","sugeng");
        komik k = new komik(p.judul,p.penulis,200);
        k.getinfoproduk();
        game g = new game(p.judul,p.penulis,8);
        g.getinfoproduk();
    }
}