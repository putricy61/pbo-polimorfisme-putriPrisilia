class BankBCA extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga BCA adalah 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biaya = 6500;
        bankTujuan = "BCA";

        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan +
            " di bank " + bankTujuan);
        System.out.println("Biaya transfer: " + biaya);
}
}