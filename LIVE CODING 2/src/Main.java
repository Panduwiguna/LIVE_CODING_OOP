public class Main {
    public static void main(String[] args) {
        System.out.println("TRANSAKSI PERBNAKAN");

        BNI bni = new BNI(1000000);
        bni.sukubunga();
        bni.transferUang(200000, "7383858958", " BNI");
        System.out.println();

        BCA bca = new BCA(1000000);
        bca.sukubunga();
        bca.transferUang(200000, "93837367376", "SEABANK");

    }
}
