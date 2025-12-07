public class PaymentTest {

    public static void main(String[] args) {
        String namaLayanan = "OVO";
        double saldoAwal = 150000.0;
        double nominalBayar = 50000.0;

        EWalletPayment myWallet = new EWalletPayment(namaLayanan, saldoAwal, nominalBayar);

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println(myWallet.getInitialBalanceInfo());
        System.out.println("----------------------------------------------");

        String statusTransaksi = myWallet.processPayment();
        System.out.println(statusTransaksi);

        System.out.println("Sisa saldo: " + (int)myWallet.getBalance());
        System.out.println(myWallet.getPaymentDetails());
        System.out.println("----------------------------------------------");

        System.out.println("\n=== UJI KASUS: SALDO TIDAK CUKUP ===");
        double nominalBayarGagal = 500000.0; 
        EWalletPayment failedWallet = new EWalletPayment("Gopay", saldoAwal, nominalBayarGagal);
        
        System.out.println(failedWallet.getInitialBalanceInfo());
        System.out.println("----------------------------------------------");

        String statusGagal = failedWallet.processPayment();
        System.out.println(statusGagal); 
        System.out.println("Sisa saldo: " + (int)failedWallet.getBalance()); 
        System.out.println(failedWallet.getPaymentDetails());
    }
}
