
public class Player {

    int id;
    String name;
    Symbol s;

    public Player(int id, String name, Symbol s) {
        this.id = id;
        this.name = name;
        this.s = s;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Symbol getS() {
        return s;
    }

    public void setS(Symbol s) {
        this.s = s;
    }

}
