class seat {
    private boolean booked = false;
    private boolean child = false;

    public int GetPrice() {
        return 8000;
    }

    public String GetTyped() {
        return "Standard";
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean isChild() {
        return child;
    }

    public void book(boolean forChild) {
        booked = true;
        child = forChild;
    }

    public void cancel() {
        booked = false;
        child = false;
    }
}

class vipseat extends seat {
    public int GetPrice() {
        return 15000;
    }

    public String GetTyped() {
        return "VIP";
    }
}
