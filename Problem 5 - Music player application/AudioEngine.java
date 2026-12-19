public class AudioEngine{

    public static Song currSong;

    public static void play(IOutputDevice device, Song song){
        currSong=song;
        device.playAudio(song);
    }

    public static void pause(Song song){
        if(currSong==song){
            System.out.println("Song Paused");
            currSong=null;
        }
    }
}