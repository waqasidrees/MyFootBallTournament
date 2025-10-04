public class Team {
    private String name;
    private String citizenship;
    public Team(String _name, String _citizenship){
        this.name = _name;
        this.citizenship = _citizenship;
    }
    public String getName(){
        return this.name;
    }
    public String getCitizenship(){
        return this.citizenship;
    }
}
