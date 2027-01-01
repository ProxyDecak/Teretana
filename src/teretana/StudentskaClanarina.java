package teretana;

import java.time.LocalDate;

public class StudentskaClanarina extends Clanarina {

    private static final double POPUST = 0.30;

    private String brojIndeksa;

    public StudentskaClanarina(LocalDate datumPocetka, String brojIndeksa) {
        super(datumPocetka);
        setBrojIndeksa(brojIndeksa);
    }

    public String getBrojIndeksa() {
        return brojIndeksa;
    }

    public void setBrojIndeksa(String brojIndeksa) {
        if (brojIndeksa == null || brojIndeksa.isBlank()) {
            throw new IllegalArgumentException("Broj indeksa je obavezan za studentsku clanarinu.");
        }
        this.brojIndeksa = brojIndeksa.trim();
    }

    @Override
    public String getNaziv() {
        return "Studentska (" + brojIndeksa + ")";
    }

    @Override
    public int getTrajanjeMeseci() {
        return 1;
    }

    // Mesecna cena uz 30% popusta.
    @Override
    public double izracunajCenu() {
        return OSNOVNA_CENA * (1 - POPUST);
    }
}
