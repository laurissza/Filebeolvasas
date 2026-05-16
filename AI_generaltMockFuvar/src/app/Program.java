package app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Program {


    public static void main(String[] args) throws IOException {
        teszteljunk();


    }

    private static void teszteljunk() throws IOException {
        System.out.println("1. Összes fuvar értéke: ");
        tesztOszzesfuvarErteke(193, 435);
        System.out.println("2. legdrágább fuvar rendszáma: ");
        tesztLegdragabb();
        System.out.println("3. legolcsóbb fuvar forintban: ");
        tesztLegolcsobbFuvar();
        System.out.println("4. hány kártyás fizetés volt: ");
        System.out.println("5. minden fizetési mód meghatározott: ");
        System.out.println("6. hány darab autó van a rendszerben: ");
        System.out.println("7: hányféle fizetési mód van: ");
        System.out.println("8. melyik autó mennyi fuvart teljesített: ");
    }

    private static void tesztOszzesfuvarErteke(int teljesOsszeg, int fuvarokSzama) throws IOException {
        List<String> mindenSor = Files.readAllLines(Paths.get("fuvarok.csv"));
        for (int i = 1; i < mindenSor.size(); i++) {
            String sor = mindenSor.get(i);
            String[] adatok = sor.split(",");

            if (adatok.length < 5) {
                int aktualisOsszeg = Integer.parseInt(adatok[2]);
                teljesOsszeg += aktualisOsszeg;
                fuvarokSzama++;
            }


        }

    }

    private static void tesztLegdragabb() throws IOException {
        List<String> mindenSor = Files.readAllLines(Paths.get("fuvarok.csv"));
        String legdragabbRendszam = " ";
        double legdragabbOsszeg = -1.0;

        for (int i = 1; i < mindenSor.size(); i++) {
            String sor = mindenSor.get(i);
            String[] adatok = sor.split(",");
            if (adatok.length >= 3) {
                String rendszam = adatok[0];
                double osszeg = Double.parseDouble(adatok[2]);
                if (osszeg > legdragabbOsszeg) {
                    legdragabbOsszeg = osszeg;
                    legdragabbRendszam = rendszam;
                }
            }
        }
        double teljesOsszeg = osszesenSzamol(mindenSor);
        System.out.println("A legdrágább fuvar rendszáma: " + legdragabbRendszam);

    }


    private static double osszesenSzamol(List<String> mindenSor) {
        double sum = 0.0;
        for (int i = 1; i < mindenSor.size(); i++) {
            String sor = mindenSor.get(i);
            String[] adatok = sor.split(",");
            if (adatok.length >= 3) {
                double osszeg = Double.parseDouble(adatok[2]);
                sum += osszeg;
            }
        }
        return sum;
    }

    private static void tesztLegolcsobbFuvar() throws IOException {
        List<String> mindenSor = Files.readAllLines(Paths.get("fuvarok.csv"));

        String legolcsobbRendszam = "";
        double legkisebbOsszeg = Double.MAX_VALUE;
        for (int i = 1; i < mindenSor.size(); i++) {
            String sor = mindenSor.get(i);
            String[] adatok = sor.split(";");

            if (adatok.length >= 3) {
                String rendszam = adatok[0];
                double osszeg = Double.parseDouble(adatok[2]);
                if (osszeg < legkisebbOsszeg) {
                    legkisebbOsszeg = osszeg;
                    legolcsobbRendszam = rendszam;
                }
            }


        }

    }
}