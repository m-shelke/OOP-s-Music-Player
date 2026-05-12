import java.util.ArrayList;
import java.util.LinkedList;

public class Album {

    // instance variable
    String title;
    String artist;

    // songArrayList to save song in list
    ArrayList<Song> songArrayList;

    // parameterize constructor
    public Album(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.songArrayList = new ArrayList<>();
    }

    // empty constructor
    public Album() {
    }

    // addSong() method to add song in songArrayList
    public boolean addSong(String title, double duration){

        // if song with this title is not exist, then add song otherwise show song already exist
        if (findSong(title) == null){
            // save song in ArrayList
            songArrayList.add(new Song(title,duration));
            System.out.println(title + " Successfully Added to List");
            return true;
        }else {
            // if exist already, then show this message
            System.out.println("Song with Name "+ title +" Already Exist in the List");
            return false;
        }
    }

    // findSong() method to find does song already exist or not
    private Song findSong(String title) {

        // for each loop with traversal
        for (Song checkSong : songArrayList){

            // if title with exist ing songArrayList, then return Song class obj
            if (checkSong.getTitle().equals(title)){
                return checkSong;
            }
        }
        // else return null
        return null;
    }

    // addToPlayList() method to add one or two.. song in playlist
    public boolean addToPlayList(int trackNumber, LinkedList<Song> playList){  // LinkedList hold the reference of it's previous and next node

        // trackNumber for to get the song at that index number form songArrayList
        int index = trackNumber - 1;
        if (index >= 0 && index <= this.songArrayList.size()){
            playList.add(this.songArrayList.get(index));
            return true;
        }else {
            System.out.println("This Album does Not have with Track Number");
            return false;
        }
    }

    // addToPlayList() is another method to add song in songArrayList using title
    public boolean addToPlayList(String title,LinkedList<Song> playList){

        // for each loop for to check song already exist or not
        for (Song checkSong : this.songArrayList){

            // if song exist in songArrayList, then only add it to playList
            if (checkSong.getTitle().equals(title)){
                playList.add(checkSong);
                return true;
            }
        }

        // if song not exist, then show this message and return false
        System.out.println("Their No Such Song in Album");
        return false;
    }
}
