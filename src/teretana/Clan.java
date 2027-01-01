package teretana;

public class Clan extends Osoba {

    // static: jedan brojac zajednicki za sve clanove.
    private static int sledeciBroj = 1;

    private final int brojClana;
    private Clanarina clanarina;

    public Clan(String ime, String prezime, String telefon, Clanarina clanarina) {
        super(ime, prezime, telefon);
        setClanarina(clanarina);
        this.brojClana = sledeciBroj;
        sledeciBroj++;
    }

    public int getBrojClana() {
        return brojClana;
    }

    public Clanarina getClanarina() {
        return clanarina;
    }

    private void setClanarina(Clanarina clanarina) {
        if (clanarina == null) {
            throw new IllegalArgumentException("Clan mora imati clanarinu.");
        }
        this.clanarina = clanarina;
    }

    // Nova clanarina moze da se uplati tek kada stara istekne.
    public void produziClanarinu(Clanarina nova) {
        if (clanarina.jeAktivna()) {
            throw new IllegalArgumentException(
                    "Clanarina jos vazi, do " + clanarina.getDatumIsteka() + ".");
        }
        setClanarina(nova);
    }

    @Override
    public String opis() {
        return "CLAN #" + brojClana + " " + getPunoIme() + ", tel: " + getTelefon()
                + ", clanarina: " + clanarina;
    }
}
