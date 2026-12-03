public class Zavod {
    private static int pocetKol;

    public static synchronized int getPocetKol() {
        return pocetKol;
    }

    public static synchronized int pridejKolo(){
        pocetKol++;
        return pocetKol;
    }
}