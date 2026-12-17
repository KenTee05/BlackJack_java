
// .
public class InvalidCardValueException extends Exception {

    // Konstruktori saa parametrina virheellisen kortin arvon.
    public InvalidCardValueException(int value) {

        // super välittää virheilmoituksen Exception-luokalle.
        super("Invalid card value: " + value);
    }

} // InvalidCardValueException-luokka päättyy.
