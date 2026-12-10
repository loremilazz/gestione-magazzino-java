public class Magazzino {
    private Prodotto elencoProdotti[];
    private int numeroProdotti;

    Magazzino(int capienzaMassima) {
        elencoProdotti = new Prodotto[capienzaMassima];
        numeroProdotti = 0;
    }

    boolean aggiungiProdotto(Prodotto p) {
        if (numeroProdotti < elencoProdotti.length) {
            elencoProdotti[numeroProdotti] = p;
            numeroProdotti++;
            return true;
        }
        return false;
    }

    void stampaInventario() {
        if (numeroProdotti == 0) {
            System.out.println("Magazzino vuoto");
        } else {
            for (int i = 0; i < numeroProdotti; i++) {
                System.out.println("Prodotto " + i + "\n" + elencoProdotti[i].toString() + "\n");
            }
        }
    }

    Prodotto cercaPerCodice(String codice) {
        for (int i = 0; i < numeroProdotti; i++) {
            if (elencoProdotti[i].getCodice().equalsIgnoreCase(codice)) {
                return elencoProdotti[i];
            }
        }
        return null;
    }

    double calcolaValoreTotale() {
        double valoreTotale = 0;
        for (int i = 0; i < numeroProdotti; i++) {
            valoreTotale += (elencoProdotti[i].getPrezzo() * elencoProdotti[i].getQuantita());
        }
        return valoreTotale;
    }

    boolean aggiornaQuantita(String codice, int nuovaQuantita) {
        for (int i = 0; i < numeroProdotti; i++) {
            if (elencoProdotti[i].getCodice().equalsIgnoreCase(codice)) {
                if (nuovaQuantita > 0) {
                    elencoProdotti[i].setQuanita(nuovaQuantita);
                    return true;
                }
            }
        }
        return false;
    }
}
