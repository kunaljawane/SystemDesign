public interface IMediator {
    void register(IColleage c);

    void sendAll(IColleage from, String msg);

    void send(IColleage from, IColleage to, String msg);
}