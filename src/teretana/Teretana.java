package teretana;

import java.util.ArrayList;
import java.util.List;

// Cuva sve osobe i radi sa njima. Ne cita sa tastature, to radi Main.
public class Teretana {

    private String naziv;
    private List<Osoba> osobe = new ArrayList<>();

    public Teretana(String naziv) {
        setNaziv(naziv);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv teretane ne sme biti prazan.");
        }
        this.naziv = naziv.trim();
    }

    public void dodajOsobu(Osoba osoba) {
        if (osoba == null) {
            throw new IllegalArgumentException("Osoba ne sme biti null.");
        }
        osobe.add(osoba);
    }

    // Polimorfizam: lista je tipa Osoba, a izvrsava se opis() stvarnog objekta.
    public void prikaziSve() {
        if (osobe.isEmpty()) {
            System.out.println("Nema unetih osoba.");
        }
        for (Osoba o : osobe) {
            System.out.println(o.opis());
        }
    }

    public List<Osoba> pretrazi(String tekst) {
        List<Osoba> rezultat = new ArrayList<>();
        for (Osoba o : osobe) {
            if (o.getPunoIme().toLowerCase().contains(tekst.toLowerCase())) {
                rezultat.add(o);
            }
        }
        return rezultat;
    }

    // Vraca null ako clan sa tim brojem ne postoji.
    public Clan nadjiClana(int brojClana) {
        for (Osoba o : osobe) {
            if (o instanceof Clan) {
                Clan clan = (Clan) o;
                if (clan.getBrojClana() == brojClana) {
                    return clan;
                }
            }
        }
        return null;
    }

    public boolean obrisiClana(int brojClana) {
        Clan clan = nadjiClana(brojClana);
        if (clan == null) {
            return false;
        }
        return osobe.remove(clan);
    }

    public void prikaziStatistiku() {
        int brojClanova = 0;
        int brojAktivnih = 0;
        double vrednostAktivnih = 0;

        for (Osoba o : osobe) {
            if (o instanceof Clan) {
                brojClanova++;
                Clanarina c = ((Clan) o).getClanarina();
                if (c.jeAktivna()) {
                    brojAktivnih++;
                    vrednostAktivnih += c.izracunajCenu();
                }
            }
        }

        System.out.println("Ukupno clanova: " + brojClanova);
        System.out.println("Ukupno trenera: " + (osobe.size() - brojClanova));
        System.out.println("Aktivnih clanarina: " + brojAktivnih);
        System.out.println("Vrednost aktivnih clanarina: "
                + String.format("%.0f", vrednostAktivnih) + " RSD");
    }
}
