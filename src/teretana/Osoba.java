package teretana;

// Apstraktna klasa: zajednicki podaci za clanove i trenere.
public abstract class Osoba {

    private String ime;
    private String prezime;
    private String telefon;

    public Osoba(String ime, String prezime, String telefon) {
        setIme(ime);
        setPrezime(prezime);
        setTelefon(telefon);
    }

    // Svaki naslednik na svoj nacin opisuje sebe.
    public abstract String opis();

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.isBlank()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno.");
        }
        this.ime = ime.trim();
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        if (prezime == null || prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno.");
        }
        this.prezime = prezime.trim();
    }

    public String getTelefon() {
        return telefon;
    }

    // Dozvoljeno: opcioni + na pocetku, pa 6 do 15 cifara.
    public void setTelefon(String telefon) {
        if (telefon == null || !telefon.matches("\\+?[0-9]{6,15}")) {
            throw new IllegalArgumentException("Telefon mora imati od 6 do 15 cifara, bez razmaka.");
        }
        this.telefon = telefon;
    }

    public String getPunoIme() {
        return ime + " " + prezime;
    }
}
