package teretana;

public class Trener extends Osoba {

    private String specijalnost;

    public Trener(String ime, String prezime, String telefon, String specijalnost) {
        super(ime, prezime, telefon);
        setSpecijalnost(specijalnost);
    }

    public String getSpecijalnost() {
        return specijalnost;
    }

    public void setSpecijalnost(String specijalnost) {
        if (specijalnost == null || specijalnost.isBlank()) {
            throw new IllegalArgumentException("Specijalnost ne sme biti prazna.");
        }
        this.specijalnost = specijalnost.trim();
    }

    @Override
    public String opis() {
        return "TRENER " + getPunoIme() + ", tel: " + getTelefon()
                + ", specijalnost: " + specijalnost;
    }
}
