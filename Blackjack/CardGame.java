
import java.util.Scanner;

public class CardGame {

    public static void main(String[] args) {

        // Scanner lukee käyttäjän syötteet
        Scanner scanner = new Scanner(System.in);

        // Luodaan korttipakka
        Deck deck = new Deck();

        // Luodaan pelaaja ja jakaja
        Player player = new Player();
        Dealer dealer = new Dealer();

        // Kysytään pelaajan nimi
        System.out.print("Enter your name: ");
        player.setName(scanner.nextLine());

        System.out.println("Welcome to Blackjack, " + player.getName() + "!");

        // Pelin pääsilmukka jatkuu, kunnes pelaaja lopettaa tai rahat loppuvat
        boolean playAgain = true;

        while (playAgain && !player.removeFromGame()) {

            // Näytetään pelaajan tämänhetkinen rahamäärä
            System.out.println("\nYour balance: " + player.getBank() + " euros");

            // Kysytään pelaajan panosta
            System.out.print("Place your bet: ");

            int bet = 0;

            // Tarkistetaan, että panos on kelvollinen
            while (bet <= 0 || bet > player.getBank()) {

                // Luetaan panos tekstinä
                String input = scanner.nextLine();

                // Yritetään muuttaa syöte kokonaisluvuksi
                try {
                    bet = Integer.parseInt(input);

                    if (bet <= 0 || bet > player.getBank()) {
                        System.out.println("Invalid bet. Enter an amount between 1 and "
                                + player.getBank() + ":");
                    }

                } catch (NumberFormatException e) {
                    // Jos käyttäjä ei kirjoita numeroa
                    System.out.println("Please enter a valid number:");
                    bet = 0;
                }
            }

            // Tallennetaan panos Player-luokkaan
            player.setBet(bet);

            System.out.println("You bet " + bet + " euros.");

            // Tyhjennetään edellisen kierroksen kortit
            player.clearHand();
            dealer.clearHand();

            // Luodaan uusi korttipakka ja sekoitetaan kortit
            deck.createDeck();
            deck.shuffle();

            // Jaetaan pelaajalle kaksi korttia
            player.addCard(deck.drawCard());
            player.addCard(deck.drawCard());

            // Jaetaan jakajalle kaksi korttia
            dealer.addCard(deck.drawCard());
            dealer.addCard(deck.drawCard());

            // Näytetään pelaajan kortit
            System.out.println("\nYour cards:");
            System.out.println(player.getHandString());

            // Näytetään jakajan korteista vain toinen
            System.out.println("\nDealer's cards:");
            System.out.println(dealer.getHandString(true));

            // Pelaajan vuoro
            boolean playerTurn = true;

            while (playerTurn && !player.bust()) {

                System.out.print("\nDo you want to Hit or Stand? (H/S): ");

                String choice = scanner.nextLine();

                // Pelaaja ottaa uuden kortin
                if (choice.equalsIgnoreCase("H")) {

                    player.addCard(deck.drawCard());

                    System.out.println("\nYour cards:");
                    System.out.println(player.getHandString());

                    // Tarkistetaan, meneekö pelaaja yli 21 pisteen
                    if (player.bust()) {
                        System.out.println("You busted!");
                    }

                // Pelaaja jää nykyiseen pistemääräänsä
                } else if (choice.equalsIgnoreCase("S")) {

                    playerTurn = false;

                } else {
                    // Virheellinen valinta
                    System.out.println("Please enter H or S.");
                }
            }

            // Jos pelaaja menee yli 21 pisteen, hän häviää
            if (player.bust()) {

                System.out.println("\nDealer wins!");
                player.loss();

            } else {

                // Näytetään jakajan kortit
                System.out.println("\nDealer's cards:");
                System.out.println(dealer.getHandString(false));

                // Jakaja ottaa kortteja, kunnes hänellä on vähintään 17 pistettä
                dealer.play(deck);

                // Näytetään jakajan lopulliset kortit
                System.out.println("\nDealer's final hand:");
                System.out.println(dealer.getHandString(false));

                // Haetaan pelaajan ja jakajan pistemäärät
                int playerTotal = player.getTotal();
                int dealerTotal = dealer.getTotal();

                System.out.println("\nYour total: " + playerTotal);
                System.out.println("Dealer total: " + dealerTotal);

                // Tarkistetaan pelin voittaja
                if (dealerTotal > 21) {

                    System.out.println("Dealer busted! You win!");
                    player.win();

                } else if (playerTotal > dealerTotal) {

                    System.out.println("You win!");
                    player.win();

                } else if (playerTotal < dealerTotal) {

                    System.out.println("Dealer wins!");
                    player.loss();

                } else {

                    System.out.println("It's a tie!");
                    player.push();
                }
            }

            // Näytetään päivitetty rahamäärä
            System.out.println("\nYour new balance: "
                    + player.getBank() + " euros");

            // Jos pelaajalla ei ole enää rahaa, peli päättyy
            if (player.removeFromGame()) {

                System.out.println("You have run out of money!");
                System.out.println("Game over!");

                playAgain = false;

            } else {

                // Kysytään, haluaako pelaaja pelata uudelleen
                System.out.print("\nDo you want to play again? (Y/N): ");

                String answer = scanner.nextLine();

                if (!answer.equalsIgnoreCase("Y")) {
                    playAgain = false;
                }
            }
        }

        // Pelin lopputulos
        System.out.println("\nThanks for playing Blackjack!");
        System.out.println("Final balance: " + player.getBank() + " euros");

        // Suljetaan Scanner
        scanner.close();
    }
}
