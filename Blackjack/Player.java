

public class Player {

    // Pelaajan alkusumma on 100 euroa
    private int bank = 100;

    // Pelaajan asettama panos
    private int bet;

    // Pelaajan nimi
    private String name;

    // Pelaajan korttikädestä vastaava Hand-olio
    private Hand hand = new Hand();

    // Palauttaa pelaajan rahamäärän
    public int getBank() {
        return bank;
    }

    // Palauttaa pelaajan panoksen
    public int getBet() {
        return bet;
    }

    // Asettaa pelaajan panoksen
    public void setBet(int newBet) {
        bet = newBet;
    }

    // Pelaaja voittaa: panos lisätään rahasummaan
    public void win() {
        bank += bet;
    }

    // Pelaaja häviää: panos vähennetään rahasummasta
    public void loss() {
        bank -= bet;
    }

    // Tasapelissä pelaajan rahat eivät muutu
    public void push() {
        // Ei muutoksia rahasummaan
    }

    // Tarkistaa, onko pelaajan korttien yhteispistemäärä yli 21
    public boolean bust() {
        return hand.calculateTotal() > 21;
    }

    // Tarkistaa, onko pelaajan rahat loppuneet
    public boolean removeFromGame() {
        return bank <= 0;
    }

    // Palauttaa pelaajan nimen
    public String getName() {
        return name;
    }

    // Asettaa pelaajan nimen
    public void setName(String newName) {
        name = newName;
    }

    // Palauttaa pelaajan korttien yhteispistemäärän
    public int getTotal() {
        return hand.calculateTotal();
    }

    // Lisää kortin pelaajan käteen
    public void addCard(Card card) {
        hand.addCard(card);
    }

    // Palauttaa pelaajan kortit tekstinä
    public String getHandString() {
        return hand.toString();
    }

    // Tyhjentää pelaajan korttikäden
    public void clearHand() {
        hand.clearHand();
    }

    // Nollaa pelaajan rahat takaisin 100 euroon
    public void resetBank() {
        bank = 100;
    }
}
