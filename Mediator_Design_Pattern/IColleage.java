public interface IColleage{
    

    public String getName();
    public void send(String msg);
    public void sendTo(IColleage to,String msg);
    public void receive(IColleage from,String msg);

    

}

