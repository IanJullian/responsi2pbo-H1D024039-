public abstract class KendaraanGalaksi {
    // ==========================================================
    // ATRIBUT/STATE (semua private)
    // ==========================================================
    private String namaKendaraan;
    private int levelEnergi;         // (0–100)
    private int kapasitasPenumpang;


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================
    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100; // Set default energi 100 saat objek dibuat
    }

    // ==========================================================
    // GETTER
    // ==========================================================

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public int getLevelEnergi() {
        return levelEnergi;
    }protected void setLevelEnergi(int levelEnergi) {
        // Validasi agar energi tidak lebih dari 100 atau kurang dari 0
        if (levelEnergi > 100) this.levelEnergi = 100;
        else if (levelEnergi < 0) this.levelEnergi = 0;
        else this.levelEnergi = levelEnergi;
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    // ==========================================================
    // METHOD BIASA
    // ==========================================================
    public final void tampilStatus() {
        System.out.println(namaKendaraan + " | Energi: " + levelEnergi + "% | Kapasitas: " + kapasitasPenumpang + " awak");
    }

    // ==========================================================
    // ABSTRACT METHOD (WAJIB DIIMPLEMENTASI SUBCLASS)
    // ==========================================================
    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarak);
    public abstract void isiEnergi(int jumlah);
}
