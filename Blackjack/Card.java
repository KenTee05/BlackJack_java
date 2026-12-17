
import java.io.Serializable;

// Card-luokka kuvaa yhtä pelikorttia.
// Serializable mahdollistaa korttiolion tallentamisen.
public class Card implements Serializable
{

    // private tarkoittaa, että näihin muuttujiin ei pääse suoraan
    // käsiksi tämän luokan ulkopuolelta.
    private char suit;
    private int value;

    // Yksityinen tyhjä konstruktori.
    // Sitä ei voi kutsua suoraan luokan ulkopuolelta.
    private Card() {

        // Asetetaan oletusarvot.
        suit = ' ';
        value = 0;
    }

    // Konstruktori luo uuden pelikortin.
    // Parametreina annetaan kortin maa ja arvo.
    // Jos arvot eivät ole sallittuja, heitetään poikkeus.
    public Card(char newSuit, int newValue)
            throws InvalidCardValueException, InvalidCardSuitException {

        // Tarkistetaan, että kortin arvo on välillä 1–13.
        if (newValue < 1 || newValue > 13) {

            // Virheellinen arvo aiheuttaa poikkeuksen.
            throw new InvalidCardValueException(newValue);

        } else {

            // Tallennetaan kortin arvo.
            this.value = newValue;
        }

        // Tarkistetaan, että kortin maa on jokin sallituista kirjaimista.
        // H = Hearts, S = Spades, D = Diamonds, C = Clubs.
        if (newSuit != 'H' && newSuit != 'S'
                && newSuit != 'D' && newSuit != 'C') {

            // Virheellinen maa aiheuttaa poikkeuksen.
            throw new InvalidCardSuitException(newSuit);

        } else {

            // Tallennetaan kortin maa.
            this.suit = newSuit;
        }
    }

    // Muuttaa kortin tiedot tekstimuotoon.
    // Esimerkiksi: Hearts 5.
    public String toString() {

        return getSuitName() + " " + this.value;
    }

    // Palauttaa kortin maan koko nimen.
    public String getSuitName() {

        String suit;

        // Tarkistetaan kortin maa ja asetetaan sitä vastaava nimi.
        if (this.suit == 'H') {
            suit = "Hearts";

        } else if (this.suit == 'S') {
            suit = "Spades";

        } else if (this.suit == 'C') {
            suit = "Clubs";

        } else if (this.suit == 'D') {
            suit = "Diamonds";

        } else {
            // Jos maa ei ole tunnistettu, palautetaan Unknown.
            suit = "Unknown";
        }

        return suit;
    }

    // Palauttaa kortin maan alkuperäisenä kirjaimena.
    public char getSuitDesignator() {

        return suit;
    }

    // Palauttaa kortin arvon sanana.
    // Esimerkiksi 1 = Ace ja 11 = Jack.
    public String getValueName() {

        String name = "Unknown";

        if (this.value == 1) {
            name = "Ace";

        } else if (this.value == 2) {
            name = "Two";

        } else if (this.value == 3) {
            name = "Three";

        } else if (this.value == 4) {
            name = "Four";

        } else if (this.value == 5) {
            name = "Five";

        } else if (this.value == 6) {
            name = "Six";

        } else if (this.value == 7) {
            name = "Seven";

        } else if (this.value == 8) {
            name = "Eight";

        } else if (this.value == 9) {
            name = "Nine";

        } else if (this.value == 10) {
            name = "Ten";

        } else if (this.value == 11) {
            name = "Jack";

        } else if (this.value == 12) {
            name = "Queen";

        } else if (this.value == 13) {
            name = "King";
        }

        return name;
    }

    // Palauttaa kortin numeroarvon.
    // Tätä metodia käytetään esimerkiksi pisteiden laskemiseen.
    public int getValue() {

        return this.value;
    }

    // Tarkistaa, ovatko kahden kortin maat samat.
    public boolean compareSuit(Card card) {

        return this.suit == card.getSuitDesignator();
    }

    // Tarkistaa, ovatko kahden kortin arvot samat.
    public boolean compareValue(Card card) {

        return this.value == card.getValue();
    }

    // Tarkistaa, ovatko kaksi korttia täysin samanlaiset.
    // Sekä maan että arvon täytyy olla samat.
    public boolean compareTo(Card card) {

        return this.suit == card.getSuitDesignator()
                && this.value == card.getValue();
    }

} // Card-luokka päättyy.
