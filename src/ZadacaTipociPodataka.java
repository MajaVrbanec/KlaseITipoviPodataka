public class ZadacaTipociPodataka {
    public static void main(String[] args) {

        // PRIMITIVNI TIPOVI PODATAKA
        //  - byte, int, short, long(0L),float(0.0f), double, char, boolean(false),
        // NEPRIMITIVNI TIPOVI PODATAKA
        //  - klase, sučelja, polja, String

        byte broj1 = 12;
        short broj3 = 35;
        int broj2 = 200;
        long broj4 = 2500L;
        float broj5 = 3.14f;
        double broj6 = 30.50;
        char znak = 'a';
        boolean tvrdnja = false;

        int a = 5;
        int b = 10;
        int c = 20;

        int zbroj = (a+b+c);
        System.out.println("Zbroj je: " + zbroj);
        int umnozak = (a*b*c);
        System.out.println("Umnozak je: " + umnozak);
        float prosjek = (float) (a+b+c) /3;  // mijenjamo tip podataka iz int u float
        System.out.println("Prosjek je: " + prosjek + "f");

        String ime = "Marko";
        String prezime = "Markic";
        System.out.println("Ucenik se zove: " + ime + " " + prezime);

        // Matematičke funkcije - funkcija Math.
        //  - kvadrat
        int d = 5;
        System.out.println("Kvadrat broja 5 je: " + Math.pow(d, 2));
        //  - potencija(5)
        System.out.println("Potencija na petu broja 5 je: " + Math.pow(d, 5));
        //  - korijen
        System.out.println("Korijen broja 5 je: " + Math.sqrt(d));
        int e = 4;
        System.out.println("Korijen broja 4 je: " + Math.sqrt(4));
        //  - zaokruzivanje
        float f = 2.9999f;
        System.out.println("Zaokruzivanje broja f: " + Math.round(f));
        //  - PI
        System.out.println("Broj PI iznosi: " + Math.PI);

    }
    
}
