package hogwarts.faculty;

import hogwarts.Hogwarts;

public class Koktevran extends Hogwarts {
    protected int intelligence; // ум
    protected int wisdom; // мудрость
    protected int wit; // остроумие
    protected int creativity; // творчество

    public Koktevran(String name, String surname, int magia, int destination, int intelligence, int wisdom, int wit, int creativity) {
        super(name, surname, magia, destination);
        this.intelligence = intelligence;
        this.wisdom = wisdom;
        this.wit = wit;
        this.creativity = creativity;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public int getWisdom() {
        return wisdom;
    }

    public void setWisdom(int wisdom) {
        this.wisdom = wisdom;
    }

    public int getWit() {
        return wit;
    }

    public void setWit(int wit) {
        this.wit = wit;
    }

    public int getCreativity() {
        return creativity;
    }

    public void setCreativity(int creativity) {
        this.creativity = creativity;
    }
}
