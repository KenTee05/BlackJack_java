
 // Dealer-luokka vastaa jakajan toiminnasta Blackjack-pelissä.
public class Dealer {

    // Jakajan kortit tallennetaan Hand-olioon.
    private Hand hand;

    // Konstruktori luo uuden jakajan.
    public Dealer() {

        // Luodaan jakajalle tyhjä korttikäsi.
        hand = new Hand();
    }

    // Lisää uuden kortin jakajan käteen.
    public void addCard(Card card) {

        // Tallennetaan kortti jakajan käteen.
        hand.addCard(card);
    }

    // Palauttaa jakajan korttien yhteispistemäärän.
    public int getTotal() {

        // Hand-luokka laskee korttien pisteet.
        return hand.calculateTotal();
    }

    // Jakajan vuoro.
    // Jakaja nostaa kortteja niin kauan kuin pisteitä on alle 17.
    public void play(Deck deck) {

        while (getTotal() < 17) {

            // Ilmoitetaan pelaajalle, että jakaja nostaa kortin.
            System.out.println("Dealer hits!");

            // Nostetaan yksi kortti pakasta ja lisätään se jakajan käteen.
            addCard(deck.drawCard());
        }
    }

    // Palauttaa jakajan kortit tekstimuodossa.
    // hideCard kertoo, piilotetaanko jakajan ensimmäinen kortti.
    public String getHandString(boolean hideCard) {

        // true tarkoittaa, että ensimmäinen kortti piilotetaan.
        // false tarkoittaa, että kaikki kortit näytetään.
        return hand.toString(true, hideCard);
    }

    // Tyhjentää jakajan kortit uuden kierroksen alussa.
    public void clearHand() {

        hand.clearHand();
    }

} // Dealer-luokka päättyy.
