
import java.io.Serializable;

// Hand-luokka tallentaa pelaajan tai jakajan kädessä olevat kortit.
// Serializable mahdollistaa olion tallentamisen esimerkiksi tiedostoon.
public class Hand implements Serializable
{
    // Taulukko, johon käden kortit tallennetaan.
    // Yhteen käteen voidaan tallentaa enintään 12 korttia.
    private Card[] theHand = new Card[12];

    // Kertoo, kuinka monta korttia kädessä tällä hetkellä on.
    // Alussa käsi on tyhjä, joten arvo on 0.
    private int numberOfCards = 0;

    // Laskee kädessä olevien korttien yhteispistemäärän.
    public int calculateTotal() {

        // Muuttuja, johon korttien pisteet lasketaan yhteen.
        int total = 0;

        // Kertoo, sisältääkö käsi ässän.
        // Ässä voi olla arvoltaan joko 1 tai 11.
        boolean aceFlag = false;

        // Käydään kaikki kädessä olevat kortit läpi yksi kerrallaan.
        for (int i = 0; i < numberOfCards; i++) {

            // Haetaan nykyisen kortin arvo.
            int value = theHand[i].getValue();

            // Blackjackissa J, Q ja K ovat kaikki 10 pisteen arvoisia.
            if (value > 10) {
                value = 10;

            // Jos kortti on ässä, merkitään se muistiin.
            } else if (value == 1) {
                aceFlag = true;
            }

            // Lisätään kortin arvo kokonaispistemäärään.
            total += value;
        }

        // Jos kädessä on ässä ja sen muuttaminen 11 pisteeksi
        // ei ylitä 21 pistettä, lisätään kokonaispisteisiin 10.
        // Ässä on tässä vaiheessa jo laskettu mukaan yhtenä pisteenä.
        if (aceFlag && total + 10 <= 21) {
            total += 10;
        }

        // Palautetaan käden lopullinen pistemäärä.
        return total;
    }

    // Palauttaa käden kortit tekstimuodossa.
    // Tätä käytetään esimerkiksi korttien tulostamiseen näytölle.
    public String toString() {

        // Kutsutaan alempana olevaa toString-metodia.
        // false tarkoittaa, ettei kyseessä ole piilotettava jakajan käsi.
        return this.toString(false, false);
    }

    // Tulostaa käden kortit ja niiden pisteet.
    // isDealer kertoo, onko kyseessä jakaja.
    // hideHoleCard kertoo, piilotetaanko jakajan ensimmäinen kortti.
    public String toString(boolean isDealer, boolean hideHoleCard) {

        // Merkkijono, johon korttien tiedot kerätään.
        String str = "";

        // Lasketaan tässä tulostettavien korttien pisteitä.
        int total = 0;

        // Kertoo, onko kädessä ässä.
        boolean aceFlag = false;

        // Tähän tallennetaan mahdollinen vaihtoehtoinen pistemäärä.
        String aceString = "";

        // Käydään kaikki käden kortit läpi.
        for (int i = 0; i < numberOfCards; i++) {

            // Jos kyseessä on jakaja ja ensimmäinen kortti pitää piilottaa,
            // kortin tietoja ei näytetä pelaajalle.
            if (isDealer && hideHoleCard && i == 0) {

                str = " Showing";

            } else {

                // Haetaan nykyisen kortin numeroarvo.
                int value = theHand[i].getValue();

                // Muuttuja, johon tallennetaan kortin tulostettava nimi.
                String valueName;

                // Kuvakortit tulostetaan kirjaimilla J, Q ja K.
                if (value > 10) {
                    valueName = theHand[i].getValueName().substring(0, 1);

                // Ässä tulostetaan kirjaimella A.
                } else if (value == 1) {
                    valueName = "A";

                // Tavalliset kortit tulostetaan numeroina.
                } else {
                    valueName = Integer.toString(value);
                }

                // Lisätään kortin arvo ja maan koko nimi tulostettavaan tekstiin.
                // Esimerkiksi 3 CLUBS tai A HEARTS.
                str += " " + valueName + " " + theHand[i].getSuitName().toUpperCase();

                // Kuvakorttien arvo on Blackjackissa 10.
                if (value > 10) {
                    value = 10;

                // Jos kortti on ässä, merkitään se muistiin.
                } else if (value == 1) {
                    aceFlag = true;
                }

                // Lisätään kortin pisteet yhteispistemäärään.
                total += value;
            }
        }

        // Jos kädessä on ässä ja sen käyttäminen 11 pisteenä
        // ei ylitä 21 pistettä, näytetään myös vaihtoehtoinen pistemäärä.
        if (aceFlag && total + 10 <= 21) {
            aceString = " or " + (total + 10);
        }

        // Jos kortti on piilotettu, ei näytetä pistemäärää.
        if (hideHoleCard) {
            return str;

        } else {

            // Muussa tapauksessa palautetaan kortit ja yhteispistemäärä.
            return str + " totals " + total + aceString;
        }
    }

    // Lisää uuden kortin pelaajan tai jakajan käteen.
    public void addCard(Card card) {

        // Tallennetaan kortti seuraavaan vapaaseen paikkaan.
        theHand[numberOfCards++] = card;
    }

    // Tyhjentää käden esimerkiksi uuden pelikierroksen alussa.
    public void clearHand() {

        // Nollataan korttien määrä.
        // Vanhoja kortteja ei tarvitse erikseen poistaa taulukosta,
        // koska niitä ei enää käsitellä.
        numberOfCards = 0;
    }

    // Tarkistaa, onko jakajan toisessa kortissa ässä tai vähintään 10.
    // Tätä voidaan käyttää tarkistamaan, onko jakajalla mahdollinen Blackjack.
    public boolean dealerPeek() {

        // Haetaan jakajan toisen kortin arvo.
        int value = theHand[1].getValue();

        // Palautetaan true, jos kortti on ässä tai vähintään 10.
        // Muussa tapauksessa palautetaan false.
        return value == 1 || value >= 10;
    }

} // Hand-luokka päättyy.
