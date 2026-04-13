import java.util.*;

class Kendaraan {
    String kode, nama;
    int harga;
    boolean tersedia = true;

    Kendaraan(String kode, String nama, int harga){
        this.kode = kode;
        this. nama = nama;
        this.harga = harga;
    }

    String getTipe(){
        return "KENDARAAN";
    }
}

class Car extends Kendaraan{
    Car(String kode, String nama, int harga){
        super(kode, nama, harga);
    }

    @Override
    String getTipe(){
        return "CAR";
    }
}

class Bike extends Kendaraan{
    Bike(String kode, String nama, int harga){
        super(kode, nama, harga);
    }

    @Override
    String getTipe(){
        return "BIKE";
    }
}

public class sewaKendaraan{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();

        Map<String, Kendaraan> map = new HashMap<>();

        for(int i = 0; i < N; i++){
            String[] cmd = sc.nextLine().split(" ");

            if (cmd[0].equals("ADD")) {
                String tipe = cmd[1];
                String kode = cmd[2];
                String nama = cmd[3];
                int harga = Integer.parseInt(cmd[4]);

                if (map.containsKey(kode)) {
                    System.out.println("Kendaraan sudah terdaftar");
                } else {
                    Kendaraan v = tipe.equals("CAR") ? new Car(kode, nama, harga) : new Bike(kode, nama, harga);
                    map.put(kode, v);
                    System.out.println(tipe + " " + kode + " berhasil ditambahkan");
                }
            }

            else if (cmd[0].equals("RENT")) {
                String kode = cmd[1];
                int hari = Integer.parseInt(cmd[2]);
                boolean promo = cmd.length == 4;

                if (!map.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else{
                    Kendaraan k = map.get(kode);

                    if (!k.tersedia) {
                        System.out.println("Kendaraan sedang disewa");
                    } else {
                        int total = k.harga * hari;

                        if (promo) {
                            if (k instanceof Car) total -= 20000;
                            else total -= 10000;
                        }

                        total = Math.max(0, total);
                        k.tersedia = false;

                        System.out.println("Total sewa " + kode + ": " + total);
                    }
                }
            }

            else if (cmd[0].equals("RETURN")) {
                String kode = cmd[1];

                if (!map.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else {
                    Kendaraan k = map.get(kode);

                    if (k.tersedia) {
                        System.out.println("Kendaraan belum disewa");
                    } else {
                        k.tersedia = true;
                        System.out.println(kode + " berhasil dikembalikan");
                    }
                }
            }

            else if (cmd[0].equals("DETAIL")) {
                String kode = cmd[1];

                if (!map.containsKey(kode)) {
                    System.out.println("Kendaraan tidak ditemukan");
                } else {
                    Kendaraan k = map.get(kode);
                    String status = k.tersedia ? "TERSEDIA" : "DISEWA";

                    System.out.println(kode + " | " + k.getTipe() + " | " + k.nama + " | harga " + k.harga + " | status " + status);
                }
            }

            else if (cmd[0].equals("COUNT")) {
                System.out.println("Total kendaraan: " + map.size());
            }
        }
    }
}