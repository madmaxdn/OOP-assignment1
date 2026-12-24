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
