package teretana;

import java.time.LocalDate;

public class GodisnjaClanarina extends Clanarina {

    private static final double POPUST = 0.20;

    public GodisnjaClanarina(LocalDate datumPocetka) {
        super(datumPocetka);
    }

    @Override
    public String getNaziv() {
        return "Godisnja";
    }

    @Override
    public int getTrajanjeMeseci() {
        return 12;
    }

    // 12 meseci uz 20% popusta.
    @Override
    public double izracunajCenu() {
        return OSNOVNA_CENA * getTrajanjeMeseci() * (1 - POPUST);
    }
}
