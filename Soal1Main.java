
package tugas9;

public class Soal1Main {
    public static void main(String[] args) {
        Soal1 s = new Soal1();
        hewan2 h2 = new hewan2();
        hewan4 h4 = new hewan4();
        hewan6 h6 = new hewan6();
        hewan8 h8 = new hewan8();
        
        System.out.println("macam-macam hewan : ");
        h2.kaki = 2;
        h2.nama = "ayam";
        h4.kaki = 4;
        h4.nama = "sapi";
        h6.kaki = 6;
        h6.nama = "capung";
        h8.kaki = 8;
        h8.nama = "laba-laba";
        
        h2.berkaki();
        h4.berkaki();
        h6.berkaki();
        h8.berkaki();
        System.out.println("contoh hewan");
        h2.namahewan();
        h4.namahewan();
        h6.namahewan();
        h8.namahewan();
    }
}