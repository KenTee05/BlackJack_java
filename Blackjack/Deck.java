
import java.util.ArrayList;
import java.util.Collections;

// Deck-luokka vastaa koko pelikorttipakasta.
public class Deck {

    // ArrayList on lista, johon voidaan lisätä ja josta voidaan poistaa kortteja.
    private ArrayList<Card> deck;

    // Konstruktori luo uuden tyhjän korttipakan.
    public Deck() {

        deck = new ArrayList<>();
    }

    // Luo kokonaisen 52 kortin pelikorttipakan.
    public void createDeck() {

        // Tyhjennetään pakka ensin mahdollisista vanhoista korteista.
        deck.clear();

        // Pelissä käytettävien maiden kirjaimet.
        // H = Hearts, S = Spades, D = Diamonds, C = Clubs.
        char[] suits = {'H', 'S', 'D', 'C'};

        // Korttien luominen voi aiheuttaa poikkeuksen,
        // jos kortin maa tai arvo on virheellinen.
        try {

            // Käydään kaikki neljä maata läpi.
            for (char suit : suits) {

                // Luodaan jokaisesta maasta kortit arvoilla 1–13.
                for (int value = 1; value <= 13; value++) {

                    // Luodaan uusi kortti ja lisätään se pakkaan.
                    deck.add(new Card(suit, value));
                }
            }

        } catch (Exception e) {

            // Tulostetaan virheilmoitus, jos pakan luomisessa tapahtuu virhe.
            System.out.println("Error creating deck: " + e.getMessage());
        }
    }

    // Sekoittaa korttipakan satunnaiseen järjestykseen.
    public void shuffle() {

        Collections.shuffle(deck);
    }

    // Nostaa yhden kortin pakasta.
    public Card drawCard() {

        // Tarkistetaan, ettei pakka ole tyhjä.
        if (deck.isEmpty()) {

            // Jos pakassa ei ole kortteja, ilmoitetaan virheestä.
            throw new IllegalStateException("Deck is empty!");
        }

        // Palautetaan pakan ensimmäinen kortti ja poistetaan se pakasta.
        return deck.remove(0);
    }

    // Muuttaa koko korttipakan sisällön tekstimuotoon.
    @Override
    public String toString() {

        // StringBuilder auttaa rakentamaan pitkän tekstin.
        StringBuilder sb = new StringBuilder();

        // Käydään kaikki pakassa olevat kortit läpi.
        for (Card card : deck) {

            // Lisätään kortin tiedot tekstiin.
            // \n tarkoittaa rivinvaihtoa.
            sb.append(card.toString()).append("\n");
        }

        // Palautetaan valmis teksti.
        return sb.toString();
    }

} // Deck-luokka päättyy.
