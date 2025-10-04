package inheritance;

class Kendaraan { // Superclass
    void bergerak() {
        System.out.println("Kendaraan bergerak maju.");
    }
}

class Mobil extends Kendaraan { // Subclass
    void nyalakanMesin() {
        System.out.println("Mesin mobil dinyalakan.");
    }
}

// Main:
// Mobil m = new Mobil();
// m.bergerak(); // Output: Kendaraan bergerak maju.
// m.nyalakanMesin(); // Output: Mesin mobil dinyalakan.