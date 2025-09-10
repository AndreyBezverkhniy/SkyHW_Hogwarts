package hogwarts.faculty;

import hogwarts.Hogwarts;

public class Puffinduy extends Hogwarts {
    protected int hardWork; // трудолюбие
    protected int loyalty; // верность
    protected int honesty; // честность

    public Puffinduy(String name, String surname, int magia, int destination, int hardWork, int loyalty, int honesty) {
        super(name, surname, magia, destination);
        this.hardWork = hardWork;
        this.loyalty = loyalty;
        this.honesty = honesty;
    }

    public int getHardWork() {
        return hardWork;
    }

    public void setHardWork(int hardWork) {
        this.hardWork = hardWork;
    }

    public int getLoyalty() {
        return loyalty;
    }

    public void setLoyalty(int loyalty) {
        this.loyalty = loyalty;
    }

    public int getHonesty() {
        return honesty;
    }

    public void setHonesty(int honesty) {
        this.honesty = honesty;
    }
}
