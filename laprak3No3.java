public class laprak3No3 {
    public static void main(String[] args) {
    int jam = 20; // 10 = kendaraan masuk pagi; 20 = kendaraan masuk malam hari;

    if (jam < 12) {
      System.out.println("Pagi, tarif Rp 5000");
    } else if (jam < 18) {
      System.out.println("Siang, tarif Rp 7000");
    } else {
      System.out.println("Malam, tarif Rp 10000");
    }
  }
}


