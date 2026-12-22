class show {
    String film;
    String hall;
    int hour;
    seat[][] seats;

    show(String film, String hall, int hour) {
        this.film = film;
        this.hall = hall;
        this.hour = hour;

        seats = new seat[5][5];
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (row < 3) {
                    seats[row][col] = new seat();
                } else {
                    seats[row][col] = new vipseat();
                }
            }
        }
    }

    void printseatMap() {
        System.out.println("\n      --- SCREEN ---");
        System.out.println("    1  2  3  4  5");
        for (int row = 0; row < 5; row++) {
            char letter = (char) ('A' + row);
            System.out.print(letter + "  ");
            for (int col = 0; col < 5; col++) {
                if (seats[row][col].isBooked()) {
                    System.out.print(" X ");
                } else {
                    System.out.print(" O ");
                }
            }
            if (row >= 3) {
                System.out.print(" VIP (wider seats)");
            }
            System.out.println();
        }
        System.out.println("O = free, X = booked");
    }

    int priceOf(seat seat) {
        if (seat.isChild()) {
            return seat.GetPrice() / 2;
        }
        return seat.GetPrice();
    }
}
