import java.util.*;

class Siswa {
    String nama;
    int saldo;

    Siswa(String nama){
        this.nama = nama;
        this.saldo = 0;
    }

    void save(int jumlah){
        saldo += jumlah;
    }

    boolean take(int jumlah){
        if (saldo < jumlah) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    String getTipe(){
        return "SISWA";
    }
}

class Reguler extends Siswa{
    Reguler(String nama){
        super(nama);
    }

    @Override
    String getTipe(){
        return "REGULER";
    }
}

class Beasiswa extends Siswa{
    Beasiswa(String nama){
        super(nama);
    }

    @Override
    boolean take(int jumlah){
        int bayar = Math.max(0, jumlah - 1000);
        if (saldo < bayar) return false;
        saldo -= bayar;
        return true;
    }

    @Override 
    String getTipe(){
        return "BEASISWA";
    }
}

public class tabungan{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();

        Map<String, Siswa> map = new HashMap<>();

        for (int i = 0; i <N; i++){
            String[] cmd = sc.nextLine().split(" ");

            if (cmd[0].equals("CREATE")){
                String tipe = cmd[1];
                String nama = cmd[2];

                if (map.containsKey(nama)) {
                    System.out.println("Akun sudah terdaftar");
                } else {
                    Siswa s = tipe.equals("REGULER") ? new Reguler(nama) : new Beasiswa(nama);
                    map.put(nama, s);
                    System.out.println(tipe + " " + nama + " berhasil dibuat");
                }
            }

            else if (cmd[0].equals("SAVE")){
                String nama = cmd[1];
                int jumlah = Integer.parseInt(cmd[2]);

                if (!map.containsKey(nama)) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    Siswa s = map.get(nama);
                    s.save(jumlah);
                    System.out.println("Saldo " + nama + ": " + s.saldo);
                }
            }

            else if (cmd[0].equals("TAKE")) {
                String nama = cmd[1];
                int jumlah = Integer.parseInt(cmd[2]);

                if (!map.containsKey(nama)) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    Siswa s = map.get(nama);
                    if (!s.take(jumlah)) {
                        System.out.println("Saldo " + nama + " tidak cukup");
                    } else {
                        System.out.println("Saldo " + nama + ": " + s.saldo);
                    }
                }
            }

            else if (cmd[0].equals("CHECK")){
                String nama = cmd[1];

                if (map.containsKey(nama)) {
                    Siswa s =map.get(nama);
                    System.out.println(nama + " | " + s.getTipe() + " | saldo: " + s.saldo);
                }
            }
        }
    }
}