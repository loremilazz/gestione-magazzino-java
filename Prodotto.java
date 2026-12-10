public class Prodotto {
    private String codice;
    private String nome;
    private double prezzo;
    private int quantita;

    Prodotto(String codice, String nome, double prezzo, int quantita) {
        this.codice = codice;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    void setCodice(String codice) {
        this.codice = codice;
    }

    void setNome(String nome) {
        this.nome = nome;
    }

    void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    void setQuanita(int quantita) {
        this.quantita = quantita;
    }

    String getCodice() {
        return codice;
    }

    String getNome() {
        return nome;
    }

    double getPrezzo() {
        return prezzo;
    }

    int getQuantita() {
        return quantita;
    }

    public String toString() {
        return "Codice: " + codice + "\nNome: " + nome + "\nPrezzo: " + prezzo + "Quantita': " + quantita;
    }

}
