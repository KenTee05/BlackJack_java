
// Tämä luokka käsittelee virheellisiä korttien maita.
public class InvalidCardSuitException extends Exception {

    // Konstruktori saa parametrina virheellisen kortin maan.
    public InvalidCardSuitException(char suit) {

        // super välittää virheilmoituksen Exception-luokalle.
        super("Invalid card suit: " + suit);
    }

} // InvalidCardSuitException-luokka päättyy.
