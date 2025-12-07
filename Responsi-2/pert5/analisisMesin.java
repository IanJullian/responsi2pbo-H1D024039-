import java.util.Arrays;
import java.util.Comparator;

class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] inventaris = new defaultMesin[5];

        inventaris[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        inventaris[1] = new mesinTraktor("Kubota MX5200", 520, 4.5);
        inventaris[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        inventaris[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        inventaris[4] = new mesinTraktorListrik("Volta FarmX", 300, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        for (int i = 0; i < inventaris.length; i++) {
            // Polimorfisme: method tampilInfo() akan menyesuaikan dengan tipe aslinya
            inventaris[i].tampilInfo(); 

            // Loop untuk menampilkan kategori dan performa
            System.out.println("Kategori: " + inventaris[i].kategoriMesin());
            System.out.println("Performa: " + inventaris[i].nilaiPerforma());
            System.out.println(); // Spasi pemisah
        }

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof)
        for (defaultMesin m : inventaris) {
            // PENTING: Cek TraktorListrik DULUAN sebelum Traktor biasa.
            // Karena TraktorListrik adalah turunan Traktor. 
            // Jika Traktor dicek duluan, Listrik akan dianggap Traktor biasa.
            
            if (m instanceof mesinMotor) {
                // Downcasting ke mesinMotor
                ((mesinMotor) m).suaraMesin();
            } 
            else if (m instanceof mesinTraktorListrik) {
                // Downcasting ke mesinTraktorListrik
                ((mesinTraktorListrik) m).suaraMesin();
            } 
            else if (m instanceof mesinTraktor) {
                // Downcasting ke mesinTraktor
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi
        defaultMesin terbaik = inventaris[0];
        
        for (defaultMesin m : inventaris) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }

        System.out.println(terbaik.namaMesin + " -> " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi
        defaultMesin[] sortedList = Arrays.copyOf(inventaris, inventaris.length);

        Arrays.sort(sortedList, new Comparator<defaultMesin>() {
            @Override
            public int compare(defaultMesin m1, defaultMesin m2) {
                // Membandingkan performa m2 vs m1 (dibalik agar descending)
                return Double.compare(m2.nilaiPerforma(), m1.nilaiPerforma());
            }
        });

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + sortedList[i].namaMesin + " -> " + sortedList[i].nilaiPerforma());
        }
    }
}
