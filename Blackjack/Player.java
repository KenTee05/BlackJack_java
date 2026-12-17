
import java.io.Serializable;

// Player-luokka sisältää kaikki pelaajaan liittyvät tiedot.
public class Player implements Serializable
{

    // Pelaajan käytettävissä oleva rahamäärä.
    private int bank;

    // Pelaajan asettama panos.
    private int bet;

    // Pelaajan nimi.
    private String name;

    // Pelaajan kortit sisältävä Hand-olio.
    private Hand hand;

    // Konstruktori luo uuden pelaajan.
    public Player() {

        // Pelaaja aloittaa 100 rahayksiköllä.
        bank = 100;

        // Luodaan pelaajalle tyhjä korttikäsi.
        hand = new Hand();
    }

    // Palauttaa pelaajan tämänhetkisen rahamäärän.
    public int getBank() {

        return bank;
    }

    // Käsittelee tilanteen, jossa pelaaja menee yli 21 pisteen.
    public void bust() {

        // Vähennetään pelaajan panos rahasaldosta.
        bank -= bet;

        // Nollataan panos.
        bet = 0;
    }

    // Käsittelee pelaajan voiton.
    public void win() {

        // Lisätään panos pelaajan rahasaldoon.
        bank += bet;

        // Nollataan panos.
        bet = 0;
    }

    // Käsittelee pelaajan häviön.
    public void loss() {

        // Vähennetään panos pelaajan rahasaldosta.
        bank -= bet;

        // Nollataan panos.
        bet = 0;
    }

    // Poistaa pelaajan pelistä asettamalla saldon arvoon -1.
    // Arvo -1 toimii merkkinä siitä, ettei pelaaja ole enää mukana.
    public void removeFromGame() {

        bank = -1;
    }

    // Asettaa pelaajan rahasaldon nollaan.
    public void resetBank() {

        bank = 0;
    }

    // Käsittelee Blackjack-voiton.
    public void blackjack() {

        // Lisätään pelaajan saldoon 1,5 kertaa panoksen arvo.
        bank += bet * 1.5;

        // Nollataan panos.
        bet = 0;
    }

    // Käsittelee tasapelin eli push-tilanteen.
    public void push() {

        // Nollataan panos.
        // Rahaa ei lisätä eikä vähennetä.
        bet = 0;
    }

    // Asettaa pelaajan panoksen.
    // Parametrina annetaan uusi panos.
    public void setBet(int newBet) {

        bet = newBet;
    }

    // Asettaa pelaajan nimen.
    public void setName(String name1) {

        name = name1;
    }

    // Palauttaa pelaajan nimen.
    public String getName() {

        return name;
    }

    // Palauttaa pelaajan korttien yhteispistemäärän.
    public int getTotal() {

        // Pyydetään Hand-luokkaa laskemaan korttien pisteet.
        return hand.calculateTotal();
    }

    // Palauttaa pelaajan nykyisen panoksen.
    public int getBet() {

        return this.bet;
    }

    // Lisää uuden kortin pelaajan käteen.
    public void addCard(Card card) {

        // Välitetään kortti Hand-luokalle tallennettavaksi.
        hand.addCard(card);
    }

    // Palauttaa pelaajan kortit tekstimuodossa.
    public String getHandString() {

        // Lisätään korttien eteen teksti Cards:.
        String str = "Cards:" + hand.toString();

        return str;
    }

    // Tyhjentää pelaajan korttikäden.
    // Tätä käytetään esimerkiksi uuden kierroksen alussa.
    public void clearHand() {

        hand.clearHand();
    }

} // Player-luokka päättyy.
