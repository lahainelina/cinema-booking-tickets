import java.util.Scanner;

public class bookingtickets {
    static Scanner input = new Scanner(System.in);
    static String seatName;
    static String snackStatus;

    static show[] shows = {
        new show("Dune", "Hall 1", 12),
        new show("Doomsday", "Hall 2", 14),
        new show("Home Alone", "Hall 1", 16),
        new show("Toy Story", "Hall 2", 18),
        new show("Backrooms", "Hall 1", 20),
        new show("The Revenant", "Hall 2", 22)
    };

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1. Show schedule");
            System.out.println("2. Show seat map");
            System.out.println("3. Book a seat");
            System.out.println("4. Cancel a seat");
            System.out.println("5. Buy snacks");
            System.out.println("0. Exit");
            choice = readNumber("Your choice: ");

            if (choice == 1) {
                printSchedule();
            } else if (choice == 2) {
                show show = chooseShow();
                if (show != null) {
                    show.printseatMap();
                }
            } else if (choice == 3) {
                bookSeat();
            } else if (choice == 4) {
                cancelSeat();
            } else if (choice == 5) {
                buySnacks();
            } else if (choice != 0) {
                System.out.println("Wrong choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    static int readNumber(String message) {
        System.out.print(message);
        return Integer.parseInt(input.nextLine().trim());
    }

    static void printSchedule() {
        System.out.println();
        for (int i = 0; i < shows.length; i++) {
            show s = shows[i];
            System.out.println((i + 1) + ". " + s.hour + ":00  " + s.hall + "  " + s.film);
        }
    }

    static show chooseShow() {
        printSchedule();
        int number = readNumber("Show number: ");
        if (number < 1 || number > shows.length) {
            System.out.println("No such show.");
            return null;
        }
        return shows[number - 1];
    }

    static seat chooseSeat(show show) {
        System.out.print("Seat (for example B3): ");
        String text = input.nextLine().trim().toUpperCase();
        seatName = text;

        if (text.length() == 2) {
            int row = text.charAt(0) - 'A';
            int col = text.charAt(1) - '1';
            if (row >= 0 && row < 5 && col >= 0 && col < 5) {
                return show.seats[row][col];
            }
        }
        System.out.println("No such seat.");
        return null;
    }

    static void bookSeat() {
        show show = chooseShow();
        if (show == null) return;

        show.printseatMap();
        seat seat = chooseSeat(show);
        if (seat == null) return;

        if (seat.isBooked()) {
            System.out.println("Sorry, this seat is already booked.");
            return;
        }

        boolean child = false;
        if (show.hour < 20) {
            System.out.print("Child ticket? (y/n): ");
            child = input.nextLine().trim().equalsIgnoreCase("y");
        }

        seat.book(child);

        int snackTotal = buySnacks();

        System.out.println("\n===== TICKET =====");
        System.out.println("Film : " + show.film);
        System.out.println("Hall : " + show.hall);
        System.out.println("Time : " + show.hour + ":00");
        System.out.println("Seat : " + seatName);
        System.out.println("Type : " + seat.GetTyped() + (child ? " (child)" : ""));
        System.out.println("Price: " + show.priceOf(seat) + " IQD");
        System.out.println("Snacks: " + snackStatus + " (" + snackTotal + " IQD)");
        System.out.println("Grand total: " + (show.priceOf(seat) + snackTotal) + " IQD");
        System.out.println("==================");
    }

    static void cancelSeat() {
        show show = chooseShow();
        if (show == null) return;

        show.printseatMap();
        seat seat = chooseSeat(show);
        if (seat == null) return;

        if (!seat.isBooked()) {
            System.out.println("This seat is not booked.");
            return;
        }

        System.out.println("Cancelled. Refund: " + show.priceOf(seat) + " IQD");
        seat.cancel();
    }

    static int buySnacks() {
        int popcornPrice = 5000;
        int sodaPrice = 2000;
        int waterPrice = 1000;
        int total = 0;
        snackStatus = "None";

        System.out.println("\n--- Snacks Menu ---");
        System.out.println("1. Popcorn (" + popcornPrice + " IQD)");
        System.out.println("2. Drink (Soda or Water)");
        System.out.println("3. Both (Popcorn + Drink)");
        System.out.println("0. No snacks");
        System.out.print("Choose snack option: ");
        int snackChoice = input.nextInt();
        input.nextLine();

        if (snackChoice == 1) {
            snackStatus = "Popcorn";
            total = popcornPrice;
        } else if (snackChoice == 2 || snackChoice == 3) {
            System.out.print("1. Soda (" + sodaPrice + ")  2. Water (" + waterPrice + "): ");
            int drinkChoice = input.nextInt();
            input.nextLine();

            if (drinkChoice == 1) {
                snackStatus = "Soda";
                total = sodaPrice;
            } else if (drinkChoice == 2) {
                snackStatus = "Water";
                total = waterPrice;
            } else {
                System.out.println("Wrong drink choice.");
                return 0;
            }

            if (snackChoice == 3) {
                snackStatus = "Popcorn + " + snackStatus;
                total = total + popcornPrice;
            }
        } else if (snackChoice != 0) {
            System.out.println("Wrong choice.");
            return 0;
        }

        System.out.println("Snacks: " + snackStatus);
        System.out.println("Snack total: " + total + " IQD");
        return total;
    }
}
