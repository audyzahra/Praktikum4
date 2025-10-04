class Hewan { // Level 1
    void makan() {
        System.out.println("Hewan makan.");
    }
}

class Mamalia extends Hewan { // Level 2
    void menyusui() {
        System.out.println("Mamalia menyusui.");
    }
}

class Kucing extends Mamalia { // Level 3
    void mengeong() {
        System.out.println("Kucing mengeong.");
    }
}

// Main:
// Kucing k = new Kucing();
// k.makan(); // dari Hewan
// k.menyusui(); // dari Mamalia
// k.mengeong(); // dari Kucing