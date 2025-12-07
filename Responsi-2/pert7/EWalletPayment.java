public class EWalletPayment implements PaymentMethod {
    private String namaLayanan;
    private double saldoPengguna;
    private double nominalPembayaran;
    private final double TRANSACTION_FEE = 2000.0;

    public EWalletPayment(String namaLayanan, double saldoPengguna, double nominalPembayaran) {
        this.namaLayanan = namaLayanan;
        this.saldoPengguna = saldoPengguna;
        this.nominalPembayaran = nominalPembayaran;
    }

    @Override
    public String processPayment() {
        double totalBiaya = this.nominalPembayaran + getTransactionFee();

        System.out.println("Memproses pembayaran sebesar " + (int)this.nominalPembayaran + "...");

        if (this.saldoPengguna >= totalBiaya) {
            this.saldoPengguna -= totalBiaya;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }
    
    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalui " + this.namaLayanan +
               " dengan biaya transaksi Rp " + (int)getTransactionFee() + ".";
    }

    @Override
    public double getTransactionFee() {
        return this.TRANSACTION_FEE;
    }

    @Override
    public double getBalance() {
        return this.saldoPengguna;
    }

    public String getInitialBalanceInfo() {
        return "Saldo awal: " + (int)this.saldoPengguna;
    }
}
