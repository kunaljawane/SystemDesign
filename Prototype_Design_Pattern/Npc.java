
public class Npc implements IClonable {

    String name;
    int health;
    int attack;
    int defence;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefence() {
        return defence;
    }

    public void setDefence(int defence) {
        this.defence = defence;
    }

    Npc(String name, int health, int attack, int defence) {
        System.out.println("Creating new object...Expensive operation");
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defence = defence;
    }

    Npc(Npc curr) {
        this.name = curr.getName();
        this.attack = curr.getAttack();
        this.defence = curr.getDefence();
        this.health = curr.getHealth();
    }

    @Override
    public Npc clone() {
        System.out.println("Returning copy of NPC saved expensive operation");
        return new Npc(this);
    }

    public void desc() {
        System.out.println("Name: " + this.getName()
                + " Health: " + this.getHealth()
                + " Attack: " + this.getAttack()
                + "\nDefence: " + this.getDefence());
    }

}
