public class Main {
    public static void main(String[] args) {

        SongCollection songs = new SongCollection();
        songs.addSong("Perfect");
        songs.addSong("Shape of You");
        songs.addSong("Photograph");

        NumberCollection numbers = new NumberCollection();
        numbers.addNumber(10);
        numbers.addNumber(20);
        numbers.addNumber(30);

        // Iterate Songs
        Iterator<String> songIterator = songs.getIterator();

        while (songIterator.hasNext()) {
            System.out.println(songIterator.next());
        }

        // Iterate Numbers
        Iterator<Integer> numberIterator = numbers.getIterator();

        while (numberIterator.hasNext()) {
            System.out.println(numberIterator.next());
        }
    }


}

