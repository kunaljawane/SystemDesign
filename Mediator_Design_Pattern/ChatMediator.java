import java.util.ArrayList;

public class ChatMediator implements IMediator {

    ArrayList<IColleage> list = new ArrayList<>();

    @Override
    public void register(IColleage c) {
        list.add(c);
    }

    // Broadcast message to everyone except sender
    @Override
    public void sendAll(IColleage from, String msg) {

        for (IColleage c : list) {

            if (c != from) {
                c.receive(from, msg);
            }
        }
    }

    // Send message to a specific user
    @Override
    public void send(IColleage from, IColleage to, String msg) {

        for (IColleage c : list) {

            if (c == to) {
                c.receive(from, msg);
                break;
            }
        }
    }
}