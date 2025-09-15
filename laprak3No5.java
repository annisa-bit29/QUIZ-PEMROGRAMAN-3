public class laprak3No5 {
    public static void main(String[] args) {
    boolean anggota = true;
    boolean sudahBayar = false;

    if (anggota) {
      System.out.println("dicek lagi");
      
      if (sudahBayar) {
        System.out.println("Akses e-book dibuka");
      } else {
        System.out.println("Harap bayar iuran dulu");
      }
    } else {
      System.out.println("SIlahkan daftar anggota dulu");
    }
  }
}
