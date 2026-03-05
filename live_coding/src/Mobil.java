public class Mobil {
    // Atribut
    private String merk;
    private boolean statusMesin; // false = mati, true = menyala
    private int kecepatan;

    // Constructor
    public Mobil (String merk) {
        this.merk = merk;
        this.statusMesin = false;
        this.kecepatan = 0;
    }

    //Method Nyalakan
    public void nyalakan() {
        this.statusMesin = true;
        this.kecepatan = 0;
        System.out.println("Mesin " + merk + " dinyalakan. Kecepatan: " + kecepatan + " km/jam.");
    }

    //Method Matikan
    public void matikan() {
        this.statusMesin = false;
        this.kecepatan = 0;
        System.out.println("Mesin " + merk + " dimatikan. Kecepatan: " + kecepatan + " km/jam.");
    }

    //Method Gas
    public void gas() {
        if (statusMesin) { 
            this.kecepatan += 5;
            System.out.println("Gas ditekan! Kecepatan " + merk + " sekarang: " + kecepatan + " km/jam.");
        } else {
            System.out.println("Gagal! Nyalakan mesin " + merk + " terlebih dahulu.");
        }
    }

    //Method Rem
    public void rem() {
        if (statusMesin) {
            if (this.kecepatan >= 5) {
                this.kecepatan -= 5;
            } else {
                this.kecepatan = 0;
            }
            System.out.println("Rem ditekan! Kecepatan " + merk + " sekarang: " + kecepatan + " km/jam.");
        } else {
            System.out.println("Gagal! Mesin " + merk + " mati, rem tidak berfungsi.");
        }
    }

}