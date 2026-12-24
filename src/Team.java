public class Team {
    private String teamName;
    private FootballPlayer[] players;
    private int size;

    public Team(String teamName, int capacity) {
        setTeamName(teamName);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        } else {
            this.players = new FootballPlayer[capacity];
        }
        this.size = 0;
    }

    public void setTeamName(String teamName) {
        if (teamName == null || teamName.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        } else {
            this.teamName = teamName;
        }
    }

    public boolean addPlayer(FootballPlayer player) {
        if (isFull() || player == null) {
            return false;
        } else {
            players[size] = player;
            size++;
            return true;
        }
    }

    public FootballPlayer findPlayerById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public boolean removePlayerById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    players[j] = players[j + 1];

                }
                players[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public int totalGoals() {
        int sum = 0;
        for (int i = 0; i < size; i++) {
            sum += players[i].getGoals();
        }
        return sum;
    }

    public double averageAge() {
        int sum = 0;
        if (isEmpty()) {
            return 0.0;
        } else {
            for (int i = 0; i < size; i++) {
                sum += players[i].getAge();
            }
            return (double)sum/size;
        }
    }
    public int countTopPlayers(){
        int top=0;
        for(int i=0;i<size;i++){
            if(players[i].isTopPlayer()){top++;}
        }
        return top;
    }
    public void printAll(){
        if(isEmpty()){
            System.out.println("Team is empty");
        }
       else{ for(int i=0;i<size;i++){
            System.out.println(players[i]);
            System.out.println("------------------");}


        }
    }

    public String getTeamName() {
        return teamName;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return players.length;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull() {
        if (size == players.length) {
            return true;
        } else {
            return false;
        }
    }
}
