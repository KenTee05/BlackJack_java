
import java.util.Scanner;

// CardGame on pelin pääluokka.
// Ohjelman suoritus alkaa main-metodista.
public class CardGame {

    public static void main(String[] args) {

        // Scannerilla luetaan pelaajan kirjoittamia vastauksia terminaalista.
        Scanner scanner = new Scanner(System.in);

        // Tervehditään pelaajaa.
        System.out.println("Welcome to Blackjack!");
        System.out.println();

        // Luodaan uusi korttipakka.
        Deck deck = new Deck();

        // Luodaan uusi pelaaja.
        Player player = new Player();

        // Luodaan jakaja.
        Dealer dealer = new Dealer();

        // Asetetaan pelaajan nimeksi Player.
        player.setName("Player");

        // Tämä muuttuja kertoo, jatketaanko pelaamista.
        // true tarkoittaa, että peli jatkuu.
        boolean playAgain = true;

        // Pelisilmukka.
        // Kaikki tämän sisällä oleva suoritetaan uudelleen,
        // kunnes pelaaja päättää lopettaa.
        while (playAgain) {

            // Luodaan uusi 52 kortin pakka.
            deck.createDeck();

            // Sekoitetaan korttipakka.
            deck.shuffle();

            // Tyhjennetään edellisen kierroksen kortit.
            player.clearHand();
            dealer.clearHand();

            // Jaetaan kaksi korttia sekä pelaajalle että jakajalle.
            for (int i = 0; i < 2; i++) {

                // Nostetaan yksi kortti pelaajalle.
                player.addCard(deck.drawCard());

                // Nostetaan yksi kortti jakajalle.
                dealer.addCard(deck.drawCard());
            }

            // Näytetään pelaajan kortit.
            System.out.println("\nYour cards:");
            System.out.println(player.getHandString());

            // Näytetään jakajan kortit.
            // Ensimmäinen kortti on piilotettu.
            System.out.println("\nDealer's cards:");
            System.out.println(dealer.getHandString(true));

            // PELAAJAN VUORO

            // Pelaaja saa nostaa kortteja niin kauan,
            // kunnes hän päättää lopettaa tai saa vähintään 21 pistettä.
            while (player.getTotal() < 21) {

                // Kysytään pelaajalta, haluaako hän uuden kortin.
                System.out.print("\nDo you want to Hit or Stand? (H/S): ");

                // Luetaan pelaajan vastaus.
                String choice = scanner.nextLine();

                // Jos pelaaja kirjoittaa H, hän haluaa uuden kortin.
                if (choice.equalsIgnoreCase("H")) {

                    // Nostetaan uusi kortti pelaajalle.
                    player.addCard(deck.drawCard());

                    // Näytetään pelaajan päivitetty korttikäsi.
                    System.out.println("\nYour cards:");
                    System.out.println(player.getHandString());

                // Jos pelaaja kirjoittaa S, hänen vuoronsa päättyy.
                } else if (choice.equalsIgnoreCase("S")) {

                    break;

                // Jos vastaus ei ole H eikä S, ilmoitetaan virheestä.
                } else {

                    System.out.println("Invalid choice!");
                }
            }

            // TARKISTETAAN PELAAJAN PISTEET

            // Jos pelaajan pisteet ylittävät 21, hän häviää heti.
            if (player.getTotal() > 21) {

                System.out.println("\nYou busted! Dealer wins.");

            } else {

                // JAKAJAN VUORO

                // Näytetään jakajan kaikki kortit.
                System.out.println("\nDealer reveals cards:");
                System.out.println(dealer.getHandString(false));

                // Jakaja alkaa nostaa kortteja.
                // Hän nostaa, kunnes pisteitä on vähintään 17.
                dealer.play(deck);

                // Näytetään jakajan lopulliset kortit.
                System.out.println("\nDealer's final hand:");
                System.out.println(dealer.getHandString(false));

                // VOITTAJAN TARKISTAMINEN

                // Jos jakajan pisteet ylittävät 21,
                // pelaaja voittaa.
                if (dealer.getTotal() > 21) {

                    System.out.println("\nDealer busted! You win!");

                // Jos pelaajalla on enemmän pisteitä kuin jakajalla,
                // pelaaja voittaa.
                } else if (player.getTotal() > dealer.getTotal()) {

                    System.out.println("\nYou win!");

                // Jos jakajalla on enemmän pisteitä,
                // jakaja voittaa.
                } else if (player.getTotal() < dealer.getTotal()) {

                    System.out.println("\nDealer wins!");

                // Jos molemmilla on yhtä paljon pisteitä,
                // tulos on tasapeli.
                } else {

                    System.out.println("\nIt's a tie!");
                }
            }

            // NÄYTETÄÄN LOPULLISET PISTEET

            System.out.println("\nYour total: " + player.getTotal());
            System.out.println("Dealer total: " + dealer.getTotal());

            // KYSYTÄÄN, HALUAAKO PELAAJA PELATA UUDELLEEN.

            System.out.print("\nPlay again? (Y/N): ");

            // Luetaan pelaajan vastaus.
            String answer = scanner.nextLine();

            // Jos pelaaja ei vastaa Y, peli lopetetaan.
            if (!answer.equalsIgnoreCase("Y")) {

                playAgain = false;
            }
        }

        // Ilmoitetaan pelaajalle, että peli on päättynyt.
        System.out.println("\nThanks for playing Blackjack!");

        // Suljetaan Scanner, koska sitä ei enää tarvita.
        scanner.close();
    }

} // CardGame-luokka päättyy.
