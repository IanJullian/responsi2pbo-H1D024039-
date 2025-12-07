class Customer {
    protected String nama;
    protected String id;
    protected double totalBelanja;  // ubah dari int ke double

    public Customer(String nama, String id, double totalBelanja) {  // ubah parameter dari int ke double
        this.nama = nama;
        this.id = id;
        this.totalBelanja = totalBelanja;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | ID: " + id + " | Total Belanja: Rp " + totalBelanja);
    }
}