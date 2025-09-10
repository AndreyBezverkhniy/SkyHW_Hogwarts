package application.hogwarts;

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

    public void print() {
        System.out.println("Студент " + name + " " + surname);
        System.out.println("Магия " + magia + ", трансгресирование " + destination);
    }

    protected static boolean isFromZeroToHandred(int x) {
        return x >= 0 && x <= 100;
    }

    public static void compareUniversaly(Hogwarts student1, Hogwarts student2) {
        if (student1 == null || student2 == null) {
            System.out.println("Can not compare when student is Null");
            return;
        }
        int sum1 = student1.magia + student1.destination;
        int sum2 = student2.magia + student2.destination;
        String studentDescription1 = student1.name + " " + student1.surname + " (" + sum1 + ")";
        String studentDescription2 = student2.name + " " + student2.surname + " (" + sum2 + ")";
        if (sum1 > sum2) {
            System.out.println(studentDescription1 + " обладает большей мощьностью магии, чем " +
                    studentDescription2);
        } else if (sum1 < sum2) {
            System.out.println(studentDescription2 + " обладает большей мощьностью магии, чем " +
                    studentDescription1);
        } else {
            System.out.println(studentDescription1 + " обладает такой же мощьностью магии, как и " +
                    studentDescription2);
        }
    }
}
