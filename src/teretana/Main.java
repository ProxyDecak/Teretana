package teretana;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner ulaz = new Scanner(System.in);
    private static final Teretana teretana = new Teretana("Snaga");

    public static void main(String[] args) {
        dodajPocetnePodatke();

        int izbor;
        do {
            prikaziMeni();
            izbor = ucitajBroj("Izbor: ");
            try {
                izvrsi(izbor);
            } catch (IllegalArgumentException e) {
                // Ovde stizu poruke iz set metoda kada podatak nije ispravan.
                System.out.println("Greska: " + e.getMessage());
            }
        } while (izbor != 0);
    }

    private static void prikaziMeni() {
        System.out.println();
        System.out.println("=== Teretana " + teretana.getNaziv() + " ===");
        System.out.println("1. Dodaj clana");
        System.out.println("2. Dodaj trenera");
        System.out.println("3. Prikazi sve");
        System.out.println("4. Pretrazi po imenu");
        System.out.println("5. Produzi clanarinu");
        System.out.println("6. Obrisi clana");
        System.out.println("7. Statistika");
        System.out.println("0. Izlaz");
    }

    private static void izvrsi(int izbor) {
        switch (izbor) {
            case 1:
                dodajClana();
                break;
            case 2:
                dodajTrenera();
                break;
            case 3:
                teretana.prikaziSve();
                break;
            case 4:
                pretrazi();
                break;
            case 5:
                produziClanarinu();
                break;
            case 6:
                obrisiClana();
                break;
            case 7:
                teretana.prikaziStatistiku();
                break;
            case 0:
                System.out.println("Dovidjenja!");
                break;
            default:
                System.out.println("Nepostojeca opcija.");
        }
    }

    private static void dodajClana() {
        String ime = ucitajTekst("Ime: ");
        String prezime = ucitajTekst("Prezime: ");
        String telefon = ucitajTekst("Telefon: ");
        Clan clan = new Clan(ime, prezime, telefon, ucitajClanarinu());
        teretana.dodajOsobu(clan);
        System.out.println("Dodat: " + clan.opis());
    }

    private static void dodajTrenera() {
        String ime = ucitajTekst("Ime: ");
        String prezime = ucitajTekst("Prezime: ");
        String telefon = ucitajTekst("Telefon: ");
        String specijalnost = ucitajTekst("Specijalnost: ");
        Trener trener = new Trener(ime, prezime, telefon, specijalnost);
        teretana.dodajOsobu(trener);
        System.out.println("Dodat: " + trener.opis());
    }

    private static void pretrazi() {
        List<Osoba> rezultat = teretana.pretrazi(ucitajTekst("Ime ili deo imena: "));
        if (rezultat.isEmpty()) {
            System.out.println("Nema rezultata.");
        }
        for (Osoba o : rezultat) {
            System.out.println(o.opis());
        }
    }

    private static void produziClanarinu() {
        Clan clan = teretana.nadjiClana(ucitajBroj("Broj clana: "));
        if (clan == null) {
            System.out.println("Clan ne postoji.");
            return;
        }
        clan.produziClanarinu(ucitajClanarinu());
        System.out.println("Produzeno: " + clan.opis());
    }

    private static void obrisiClana() {
        if (teretana.obrisiClana(ucitajBroj("Broj clana: "))) {
            System.out.println("Clan je obrisan.");
        } else {
            System.out.println("Clan ne postoji.");
        }
    }

    // Povratni tip je roditelj, a vraca se objekat konkretne vrste.
    private static Clanarina ucitajClanarinu() {
        System.out.println("1. Mesecna  2. Godisnja  3. Studentska");
        int vrsta = ucitajBroj("Vrsta clanarine: ");
        switch (vrsta) {
            case 1:
                return new MesecnaClanarina(LocalDate.now());
            case 2:
                return new GodisnjaClanarina(LocalDate.now());
            case 3:
                return new StudentskaClanarina(LocalDate.now(), ucitajTekst("Broj indeksa: "));
            default:
                throw new IllegalArgumentException("Nepostojeca vrsta clanarine.");
        }
    }

    private static String ucitajTekst(String poruka) {
        System.out.print(poruka);
        return ulaz.nextLine().trim();
    }

    // Ponavlja pitanje dok korisnik ne unese ceo broj.
    private static int ucitajBroj(String poruka) {
        while (true) {
            try {
                return Integer.parseInt(ucitajTekst(poruka));
            } catch (NumberFormatException e) {
                System.out.println("Unesite ceo broj.");
            }
        }
    }

    // Podaci za demonstraciju. Marko namerno ima isteklu clanarinu.
    private static void dodajPocetnePodatke() {
        LocalDate danas = LocalDate.now();
        teretana.dodajOsobu(new Trener("Jelena", "Jovic", "0641112223", "Kros trening"));
        teretana.dodajOsobu(new Clan("Ana", "Petrovic", "0601234567", new GodisnjaClanarina(danas)));
        teretana.dodajOsobu(new Clan("Marko", "Ilic", "0617654321", new MesecnaClanarina(danas.minusMonths(3))));
        teretana.dodajOsobu(new Clan("Iva", "Kovac", "0629876543", new StudentskaClanarina(danas, "IT 12/24")));
    }
}
