import java.util.ArrayList;
import java.util.HashMap;

public class Tournament {
    String tournamentName;
    ArrayList<Team> teams= new ArrayList<>();
    ArrayList<Match> matches= new ArrayList<>();
    ArrayList<Team> Team_schedule= new ArrayList<>();
    ArrayList<Integer>  points= new ArrayList<>();
    Tournament(String _tournamentName, ArrayList<Team> _teams) {
        this.tournamentName= _tournamentName;
        this.teams= _teams;
        for (int i=0; i<this.teams.size();i++) {
            this.points.add(0);

        }
    }
    public void Schedule()
    {
        for(int i=0; i< teams.size() -1; i++){

            for(int j=i+1; j<teams.size() ; j++){
                System.out.println("Match:" + teams.get(i).getName() + " VS " + teams.get(j).getName());

                Match m= new Match(teams.get(i),teams.get(j));
                matches.add(m);
                Team winner = m.Winner();
                if (winner == null) {
                    this.points.set(i, this.points.get(i)+1);
                    this.points.set(j,this.points.get(j)+1);
                }
                else if (m.Winner() == this.teams.get(i)) {
                    System.out.println("Winner is : " + winner.getName());
                    this.points.set(i, this.points.get(i)+2);
                }
                else {
                    System.out.println("Winner is : " + winner.getName());
                    this.points.set(j, this.points.get(j)+2);
                }
            }

        }



    }
    public void Score_Table(){
        int max=0;
        Team Winner=null;
        for(int i = 0; i< teams.size(); i++){
            System.out.println("Team:"+teams.get(i).getName()+ "Points:" + this.points.get(i));
            if (this.points.get(i)>max){
                max=this.points.get(i);
                Winner=teams.get(i);
            }
        }
        System.out.println("Winner:"+Winner.getName()+ " of the Tournament: "+ tournamentName);
    }

    //  System.out.println("Winner: ")


}
