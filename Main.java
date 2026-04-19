public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        System.out.println("=== OVERLOADING ===");
        bank.transferUang(100000, "12345");
        bank.transferUang(200000, "12345", "Mandiri");
        bank.transferUang(300000, "12345", "Mandiri", "Bayar UKT");
        bank.sukuBunga();

        System.out.println("\n=== OVERRIDING BNI ===");
        bni.transferUang(500000, "67890", "Bebas");
        bni.sukuBunga();

        System.out.println("\n=== OVERRIDING BCA ===");
        bca.transferUang(700000, "54321", "Bebas");
        bca.sukuBunga();
    }
}