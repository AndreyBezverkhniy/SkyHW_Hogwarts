package hogwarts.faculty;

import hogwarts.Hogwarts;

public class Griffindor extends Hogwarts {
    protected int nobility; // благородство
    protected int honor; // честь
    protected int courage; // храбрость

    public Griffindor(String name, String surname, int magia, int destination, int nobility, int honor, int courage) {
        super(name, surname, magia, destination);
        this.nobility = nobility;
        this.honor = honor;
        this.courage = courage;
    }

    public int getNobility() {
        return nobility;
    }

    public void setNobility(int nobility) {
        this.nobility = nobility;
    }

    public int getHonor() {
        return honor;
    }

    public void setHonor(int honor) {
        this.honor = honor;
    }

    public int getCourage() {
        return courage;
    }

    public void setCourage(int courage) {
        this.courage = courage;
    }
}
