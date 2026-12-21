public class FootballPlayer {
    String name;
    int age;
    int goals;
    double rating;
    boolean available;

    public void scoreGoal() {
        goals++;
    }

    public void train() {
        rating += 0.5;
    }

    public void getInjured() {
        available = false;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Goals: " + goals);
        System.out.println("Rating: " + rating);
        System.out.println("Availability: " + available);


    }
}
