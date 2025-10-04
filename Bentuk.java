package inheritance;

class Bentuk { // Superclass
    void gambar() {
        System.out.println("Menggambar sebuah bentuk.");
    }
}

class Lingkaran extends Bentuk { // Subclass 1
    void hitungLuas() { System.out.println("Menghitung luas lingkaran."); }
}

class Persegi extends Bentuk { // Subclass 2
    void hitungKeliling() { System.out.println("Menghitung keliling persegi."); }
}

// Main:
// Lingkaran l = new Lingkaran(); l.gambar();
// Persegi p = new Persegi(); p.gambar();