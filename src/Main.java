public class Main {
    public static void main(String[] args) {
        FootballPlayer player1 = new FootballPlayer("Messi", 25, 91, 96, true);
        FootballPlayer player2 = new FootballPlayer("Neymar", 23, 36, 91, true);
        FootballPlayer player3 = new FootballPlayer("Suarez", 28);
        FootballPlayer player4 = new FootballPlayer("Iniesta");
        System.out.println("---- PLAYER CREATION ----");
        System.out.println(player1);
        System.out.println("------------------");
        System.out.println(player2);
        System.out.println("------------------");
        System.out.println(player3);
        System.out.println("------------------");
        System.out.println(player4);
        System.out.println("------------------");
        System.out.println("---- PLAYER ACTIONS ----");
        player1.scoreGoal();
        player1.scoreGoal();
        player2.train();
        player2.train();
        System.out.println("Rating after training: " + player2.getRating());
        player3.getInjured();
        System.out.println("Available after injury: " + player3.isAvailable());
        player3.recovery();
        System.out.println("Available after recovery: " + player3.isAvailable());
        player2.setName("Neymar Jr");
        player2.setAge(24);
        player2.setRating(92.5);
        System.out.println("---- PLAYERS AFTER METHODS ----");
        System.out.println(player1);
        System.out.println("------------------");
        System.out.println(player2);
        System.out.println("------------------");
        System.out.println(player3);
        System.out.println("------------------");
        System.out.println(player4);
        System.out.println("------------------");
        System.out.println("---- PLAYER GETTERS ----");
        System.out.println("ID: " + player1.getId());
        System.out.println("Name: " + player1.getName());
        System.out.println("Age: " + player1.getAge());
        System.out.println("Goals: " + player1.getGoals());
        System.out.println("Rating: " + player1.getRating());
        System.out.println("Availability: " + player1.isAvailable());
        System.out.println("Top Player: " + player1.isTopPlayer());
        System.out.println("---- TEAM CREATION ----");
        Team team1 = new Team("Prime Barcelona", 4);
        System.out.println("Team name: " + team1.getTeamName());
        System.out.println("Size: " + team1.getSize());
        System.out.println("Capacity: " + team1.getCapacity());
        System.out.println("Empty: " + team1.isEmpty());
        System.out.println("Full: " + team1.isFull());
        team1.printAll();
        System.out.println("---- ADDING PLAYERS ----");
        System.out.println("Adding Messi: " + team1.addPlayer(player1));
        System.out.println("Adding Neymar Jr: " + team1.addPlayer(player2));
        System.out.println("Adding Suarez: " + team1.addPlayer(player3));
        System.out.println("Adding Iniesta: " + team1.addPlayer(player4));
        System.out.println("Size: " + team1.getSize());
        System.out.println("Empty: " + team1.isEmpty());
        System.out.println("Full: " + team1.isFull());
        FootballPlayer player5 = new FootballPlayer("Xavi", 32, 20, 93, true);
        System.out.println("Adding Xavi: " + team1.addPlayer(player5));
        team1.printAll();
        System.out.println("---- SETTERS AND GETTERS ----");
        team1.setTeamName("FC Barcelona");
        System.out.println("New name: " + team1.getTeamName());
        System.out.println("---- TEAM STATISTICS ----");
        System.out.println("Total Goals: " + team1.totalGoals());
        System.out.println("Average age: " + team1.averageAge());
        System.out.println("Top players: " + team1.countTopPlayers());
        System.out.println("---- FIND PLAYER ----");
        System.out.println(team1.findPlayerById(player2.getId()));
        System.out.println("Searching for invalid ID: " + team1.findPlayerById(999));
        System.out.println("---- REMOVE PLAYER ----");
        System.out.println("Removing Neymar: " + team1.removePlayerById(player2.getId()));
        System.out.println("Removing Neymar again: " + team1.removePlayerById(player2.getId()));
        System.out.println("Size: " + team1.getSize());
        System.out.println("Full: " + team1.isFull());
        System.out.println("After removing: ");
        team1.printAll();
        System.out.println("---- ADDING NEW PLAYER ----");
        System.out.println("Adding Xavi: " + team1.addPlayer(player5));
        System.out.println("Size: " + team1.getSize());
        System.out.println("Full: " + team1.isFull());
        System.out.println("Total goals: " + team1.totalGoals());
        System.out.println("Average age: " + team1.averageAge());
        System.out.println("Top players: " + team1.countTopPlayers());
        System.out.println("---- Validation,Exseption ----");
        try {
            FootballPlayer invalidPlayer = new FootballPlayer("", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            FootballPlayer invalidPlayer2 = new FootballPlayer("Baira", 19, -5, 30, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        try {
            player1.setAge(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        try {
            player1.setRating(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        try {
            Team team2 = new Team("Real madrid", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        try {
            Team team3 = new Team("", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error " + e.getMessage());
        }
        System.out.println("Program continues successfully");


    }


}