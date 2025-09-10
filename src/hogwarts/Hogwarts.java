package hogwarts;

public class Hogwarts {
    protected String name;
    protected String surname;
    protected int magia;
    protected int destination;

    public Hogwarts(String name, String surname, int magia, int destination) {
        this.name = name;
        this.surname = surname;
        this.magia = magia;
        this.destination = destination;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getMagia() {
        return magia;
    }

    public void setMagia(int magia) {
        this.magia = magia;
    }

    public int getDestination() {
        return destination;
    }

    public void setDestination(int destination) {
        this.destination = destination;
    }
}
