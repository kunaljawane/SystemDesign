
public class Main {

    public static void main(String[] args) {
        Npc tommy = new Npc("Tommy", 100, 100, 100);

        tommy.desc();

        Npc jerry = tommy.clone();
        jerry.setName("Jerry");
        jerry.desc();

    }
}
