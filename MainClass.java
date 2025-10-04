public class MainClass {
    public static void main(String[] args) {
        Pegawai p = new Pegawai();

        // Mengubah nilai menggunakan Setter
        p.setNama("Budi Santoso");
        p.setGaji(5000000);

        // Mengakses (mengambil) nilai menggunakan Getter
        System.out.println("Nama Pegawai: " + p.getNama()); // Output: Budi Santoso
        System.out.println("Gaji Pegawai: " + p.getGaji()); // Output: 5000000

        // Mencoba mengakses variabel private secara langsung (akan error/tidak diizinkan)
        // p.nama = "Ahmad"; // ERROR: nama memiliki akses private

        // Contoh Setter dengan validasi
        p.setGaji(-1000000); // Output: Gaji harus bernilai positif.
        System.out.println("Gaji Setelah Validasi: " + p.getGaji()); // Output: 0
    }

    @Override
    public String toString() {
        return "MainClass []";
    }
} 
