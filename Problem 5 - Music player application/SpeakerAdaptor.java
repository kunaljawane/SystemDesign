public class SpeakerAdaptor implements IOutputDevice{

    SpeakerAudio s= new SpeakerAudio();   

    @Override
    public void playAudio(Song song){
        System.out.println("Inside adaptor");
        s.playWithSpeaker(song);
    }
}