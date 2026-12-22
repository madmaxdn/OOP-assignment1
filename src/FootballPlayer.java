public class FootballPlayer {
    private String name;
    private int age;
    private int goals;
    private double rating;
    private boolean available;
    private static int nextId = 1;
    private final int id;

    public FootballPlayer(String name, int age, int goals, double rating, boolean available) {
        setName(name);
        setAge(age);
        if (goals < 0) {
            throw new IllegalArgumentException("Invalid goals");
        } else {
            this.goals = goals;
        }
        setRating(rating);
        this.available = available;
        this.id = nextId++;
    }

    public FootballPlayer(String name, int age) {
        this(name, age, 0, 70.0, true);
    }

    public FootballPlayer(String name) {
        this(name, 18);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGoals() {
        return goals;
    }

    public double getRating() {
        return rating;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 16 || age > 45) {
            throw new IllegalArgumentException("Invalid age");
        } else {
            this.age = age;
        }
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 100) {
            throw new IllegalArgumentException("Invalid rating");
        } else {
            this.rating = rating;
        }
    }

    public void scoreGoal() {
        goals++;
    }

    public void train() {
        if (rating <= 99.5) {
            rating += 0.5;
        } else {
            rating = 100;
        }


    }

    public void getInjured() {
        available = false;
    }

    public void recovery() {
        available = true;
    }

    public boolean isTopPlayer() {
        if (goals >= 20 && rating >= 90.0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + "\nName: "
                + name + "\nAge: "
                + age + "\nGoals: "
                + goals + "\nRating: "
                + rating + "\nAvailable: " + available +
                "\nTop player: " + isTopPlayer();
    }

    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Goals: " + goals);
        System.out.println("Rating: " + rating);
        System.out.println("Availability: " + available);
        System.out.println("Top player: " + isTopPlayer());


    }
}
