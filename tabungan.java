import java.util.*;

abstract class Siswa {
    protected String nama;
    protected int saldo;
    protected String tipe;

    public Siswa(String nama){
        this.nama = nama;
        this.saldo = 0;
    }

    public void Nyetor(int jumlah){
        this.saldo += jumlah;
        System.out.println("Saldo " + nama + ": " + this.saldo);
    }

    public abstract void Tarik(int jumlah);

    public void check(){
        System.out.println(nama + " | " + tipe + " | saldo: " + saldo);
    }
}

class Reguler extends Siswa {
    public Reguler(String nama){
        super(nama);
        this.tipe = "REGULER";
    }

    @Override
    public void Tarik(int jumlah) {
        if (saldo >= jumlah){
            saldo -= jumlah;
            System.out.println("Saldo " + nama + ": " + saldo);
        } else {
            System.out.println("Saldo " + nama + " tidak cukup");
        }
    }
}

class Beasiswa extends Siswa {
    public Beasiswa (String nama){
        super(nama);
        this.tipe = "BEASISWA";
    }

    @Override
    public void Tarik(int jumlah){
        if (saldo >= (jumlah - 1000)) {
            saldo -= (jumlah - 1000);
            System.out.println("Saldo " + nama + ": " + saldo);
        } else {
            System.out.println("Saldo " + nama + " tidak cukup");
        }
    }
}

public class tabungan {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Map<String, Siswa> db = new HashMap<>();

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] p = line.split(" ");
            String cmd = p[0];

            if (cmd.equals("CREATE")) {
                String tipe = p[1];
                String nama = p[2];
                if (db.containsKey(nama)) {
                    System.out.println("Akun sudah terdaftar");
                } else {
                    Siswa s = tipe.equals("REGULER") ? new Reguler(nama) : new Beasiswa(nama);
                    db.put(nama, s);
                    System.out.println(tipe + " " + nama + " berhasil dibuat");
                }
            } else if (cmd.equals("SAVE")){
                String nama = p[1];
                int jumlah = Integer.parseInt(p[2]);
                if (db.containsKey(nama)) {
                    db.get(nama).Nyetor(jumlah);
                } else {
                    System.out.println("Akun tidak ditemukan");
                }
            } else if (cmd.equals("TAKE")) {
                String nama = p[1];
                int jumlah = Integer.parseInt(p[2]);
                if (db.containsKey(nama)) {
                    db.get(nama).Tarik(jumlah);
                } else {
                    System.out.println("Akun tidak ditemukan");
                }
            } else if (cmd.equals("CHECK")) {
                String nama = p[1];
                if (db.containsKey(nama)) {
                    db.get(nama).check();
                } 
            }
        }
    }
}