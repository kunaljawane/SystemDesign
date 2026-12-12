public class User implements IColleage {

    IMediator med;
    String name;

    User(IMediator med, String name) {
        this.med = med;
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void send(String msg) {
        med.sendAll(this, msg);
    }

    @Override
    public void sendTo(IColleage to, String msg) {
        med.send(this, to, msg);
    }

    @Override
    public void receive(IColleage from, String msg) {
        System.out.println(from.getName() + " : " + msg);
    }
}