public class Main{
    public static void main(String[] args) {

        System.out.println("Welcome to DUBU Music Player");
        Song yeda_yung = new Song("yeda_yung","yung_dsa","c/desktop");
        Song kalyani = new Song("Kalyani","Shreya Ghoshal" , "c/desktop");

        DeviceManager spotify = DeviceManager.getInstance();

        spotify.connect(DeviceType.SPEAKER);

        IOutputDevice currDevice= spotify.getDevice();

        AudioEngine.play(currDevice, kalyani);


        System.out.println("\nPlaylist testing-----------------");

        PlayListManager manager = PlayListManager.getInstance();

        PlayList favList = manager.createPlayList("fav");

        manager.addToPlayList(favList, kalyani);
        manager.addToPlayList(favList, yeda_yung);

        System.out.println(manager.getPlayList("fav"));

        favList.playAll(currDevice);

    }
}