package teretana;

import java.time.LocalDate;

public class MesecnaClanarina extends Clanarina {

    public MesecnaClanarina(LocalDate datumPocetka) {
        super(datumPocetka);
    }

    @Override
    public String getNaziv() {
        return "Mesecna";
    }

    @Override
    public int getTrajanjeMeseci() {
        return 1;
    }

    @Override
    public double izracunajCenu() {
        return OSNOVNA_CENA;
    }
}
