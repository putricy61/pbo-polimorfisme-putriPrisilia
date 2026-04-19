class BankBNI extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga BNI adalah 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biaya = 4000;
        bankTujuan = "BNI";

        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan +
                " di bank " + bankTujuan);
        System.out.println("Biaya transfer: " + biaya);
}
}