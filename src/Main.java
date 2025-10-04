import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Team toulouse= new Team ("toulouse", "france");
        Team Lyon = new Team ("Lyon", "France");
        Team Paris = new Team ("Paris", "France");
        Team Nantes = new Team ("Nantes", "France");
        Team Nice = new Team ("Nice", "France");
        Team Marseille = new Team ("Marseille", "France");
        Team Lille = new Team("Lille", "France");
        Team Reims = new Team("Reims", "France");
        ArrayList<Team> teams= new ArrayList<>(Arrays.asList(toulouse,Lyon,Paris, Nantes, Nice, Marseille, Lille, Reims));
        Tournament tournament= new Tournament("WorldCup",teams);
        tournament.Schedule();
        tournament.Score_Table();
        //Match result= new Match(toulouse, Lyon);
        //System.out.println(toulouse.getName());
        //System.out.println(toulouse.getCitizenship());
        //System.out.println(Lyon.getName());
        //System.out.println(Lyon.getCitizenship());
        //System.out.println("Winner is : "+ result.Winner().getName());
        }
    }
