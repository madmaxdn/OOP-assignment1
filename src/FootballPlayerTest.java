public class FootballPlayerTest {
    public static void main(String[] args) {
        FootballPlayer player1 = new FootballPlayer("Messi", 25, 10, 95, true);
        if (player1.getGoals() == 10) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        FootballPlayer player2 = new FootballPlayer("Mbappe turtle");
        if (player2.getAge() == 18 && player2.getGoals() == 0 && player2.getRating() == 70.0 && player2.isAvailable()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.scoreGoal();
        if (player1.getGoals() == 11) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.train();
        if (player1.getRating() == 95.5) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.getInjured();
        if (player1.isAvailable()) {
            System.out.println("FAIL");
        } else {
            System.out.println("PASS");
        }
        player1.recovery();
        if (player1.isAvailable()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        if (player1.getId() != player2.getId()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        player1.setRating(99.8);
        player1.train();
        if (player1.getRating() == 100) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        FootballPlayer player3 = new FootballPlayer("Neymar", 26, 20, 90, true);
        if (player3.isTopPlayer()) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        try {
            FootballPlayer invalidPlayer = new FootballPlayer("", 25);
            System.out.println("FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS");
        }
        try {
            player1.setAge(-10);
            System.out.println("FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS");
        }
        try {
            player1.setRating(150);
            System.out.println("FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS");
        }


    }
}