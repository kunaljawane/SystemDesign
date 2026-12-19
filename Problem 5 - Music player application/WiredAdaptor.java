public class WiredAdaptor implements IOutputDevice{

    WiredAudio w= new WiredAudio();   
    @Override
    public void playAudio(Song song){
        System.out.println("Inside adaptor");
        w.playWithWired(song);
    }
}