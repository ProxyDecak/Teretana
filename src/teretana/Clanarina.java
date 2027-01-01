package teretana;

import java.time.LocalDate;

// Apstraktna klasa: ne postoji "clanarina uopste", samo konkretna vrsta.
public abstract class Clanarina implements Naplativo {

    // Zajednicka osnovna cena (RSD) od koje polaze sve vrste clanarina.
    protected static final double OSNOVNA_CENA = 3000;

    private LocalDate datumPocetka;

    public Clanarina(LocalDate datumPocetka) {
        setDatumPocetka(datumPocetka);
    }

    // Svaka vrsta clanarine sama odredjuje naziv i trajanje.
    public abstract String getNaziv();

    public abstract int getTrajanjeMeseci();

    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(LocalDate datumPocetka) {
        if (datumPocetka == null || datumPocetka.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum pocetka ne sme biti prazan ni u buducnosti.");
        }
        this.datumPocetka = datumPocetka;
    }

    public LocalDate getDatumIsteka() {
        return datumPocetka.plusMonths(getTrajanjeMeseci());
    }

    // Clanarina vazi i na sam dan isteka.
    public boolean jeAktivna() {
        return !LocalDate.now().isAfter(getDatumIsteka());
    }

    @Override
    public String toString() {
        String stanje = jeAktivna() ? "aktivna" : "ISTEKLA";
        return getNaziv() + ", " + String.format("%.0f", izracunajCenu()) + " RSD, do "
                + getDatumIsteka() + " (" + stanje + ")";
    }
}
