import java.util.Random;

public class Match {
    Team teamA;
    Team teamB;
    int scoreA;
    int scoreB;
    Random ang=new Random();

    Match(Team _teamA, Team _teamB) {
        this.teamA = _teamA;
        this.teamB = _teamB;
        scoreA = 0;
        scoreB = 0;

    }
    public Team Winner(){
        scoreA = ang.nextInt(11);
        scoreB = ang.nextInt(11);
        if (scoreA == scoreB)
                return null;
        else if (scoreA > scoreB)
        return teamA;
        else
            return teamB;
    }
}
