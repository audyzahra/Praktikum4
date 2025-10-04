public class Pegawai {
    // Atribut 'private' untuk Data Hiding (Enkapsulasi)
    private String nama;
    private int gaji;

    // 1. Method Setter untuk mengubah nilai nama
    public void setNama(String namaBaru) {
        // Logika validasi bisa ditambahkan di sini
        if (namaBaru != null && !namaBaru.trim().isEmpty()) {
            this.nama = namaBaru;
        } else {
            System.out.println("Nama tidak valid.");
        }
    }

    // 2. Method Getter untuk mengambil nilai nama
    public String getNama() {
        return this.nama;
    }

    // 3. Method Setter untuk gaji (dengan validasi)
    public void setGaji(int gajiBaru) {
        if (gajiBaru >= 0) {
            this.gaji = gajiBaru;
        } else {
            this.gaji = 0; // Gaji minimum 0
            System.out.println("Gaji harus bernilai positif.");
        }
    }

    // 4. Method Getter untuk gaji
    public int getGaji() {
        return this.gaji;
    }
}

