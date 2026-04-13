import java.util.*;

public class klinikSapi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama;
        while (true) {
            nama = sc.nextLine();
            if(nama.matches("[a-zA-Z]+")) break;
            System.out.println("Mooo! Nama harus pakai huruf, bukan angka atau simbol!");
        }

        int berat;
        while (true) {
            try {
                berat = Integer.parseInt(sc.nextLine());
                if(berat > 0) break;
            } catch (Exception e){}
            System.out.println("Sapi Astral? Masukkan berat yang valid dulu, bestie!");
        }

        String layanan;
        while (true) {
            layanan = sc.nextLine();
            if(layanan.equals("spa") || layanan.equals("potong_kuku") || layanan.equals("grooming"))
                break;
            System.out.println("Pilih spa, potong_kuku, atau grooming! Sapi kamu mau dirawat apa, sih?");
        }

        String kelas;
        while (true) {
            kelas = sc.nextLine();
            if(kelas.equals("reguler") || kelas.equals("vip")) break;
            System.out.println("Pilih reguler atau vip! Sapi kamu mau treatment sultan atau biasa aja?");
        }

        double harga = layanan.equals("spa") ? 8000 : layanan.equals("potong_kuku") ? 6000 : 10000;

        double biayaDasar = berat * harga;
        double diskon = (berat > 30) ? biayaDasar * 0.1 : 0;
        double tambahan = kelas.equals("vip") ? biayaDasar * 0.2 : 0;

        double subtotal = biayaDasar - diskon + tambahan;
        double pajak = subtotal * 0.08;
        double total = subtotal + pajak;

        if (nama.equals("Moo") || nama.equals("Mooo") || nama.equals("Moooo")) {
            total = 0;
        }

        System.out.println("=============== NOTA KLINIK SAPI ===============");
        System.out.println("Nama Sapi: " + nama);
        System.out.println("Berat: " + berat + "kg");
        System.out.println("Jenis Layaan: " + layanan);
        System.out.println("Kelas: " + kelas);
        System.out.println("Biaya Dasar: Rp " + biayaDasar);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Biaya Tambahan VIP: Rp " + tambahan);
        System.out.println("Subtotal: Rp " + subtotal);
        System.out.println("Pajak: Rp " + pajak);
        System.out.println("Total Biaya: Rp " + total);
        System.out.println("==================================================");

        if (total == 0) {
            System.out.println("Terima kasih, " + nama + "  ! Sapi spesial memang beda perlakuan~");
        } else {
            System.out.println("Terima kasih, " + nama + " ! Semoga sapinya makin glow up.");
        }
    }
}
