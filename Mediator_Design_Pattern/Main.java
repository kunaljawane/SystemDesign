public class Main {

    public static void main(String[] args) {

        IMediator med = new ChatMediator();

        User dudu = new User(med, "Dudu");
        User bubu = new User(med, "Bubu");

        med.register(dudu);
        med.register(bubu);

        dudu.send("Hello everyone!");

        dudu.sendTo(bubu, "Hello Bubu, how are you?");
    }
}