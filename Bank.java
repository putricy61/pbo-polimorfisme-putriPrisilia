class Bank {

    // 1. Transfer biasa
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan);
    }

    // 2. Transfer beda bank
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biaya = 6500;

        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan +
            " di bank " + bankTujuan);

        System.out.println("Biaya transfer: " + biaya);
    }

    // 3. Transfer + berita
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        int biaya = 6500;

        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan +
                " di bank " + bankTujuan + " dengan berita: " + berita);

        System.out.println("Biaya transfer: " + biaya);
    }

    // Suku bunga default
    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }
}