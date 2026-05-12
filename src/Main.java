import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // ArrayList of Album
    private static final ArrayList<Album> albumArrayList = new ArrayList<>();

    public static void main(String[] args) {

        // Album-1 with title and Artist
        Album album = new Album("Album_1","AC/DC");
        // adding song inside Album-1
        album.addSong("TNT",4.5);
        album.addSong("Highway",3.5);
        album.addSong("Highway",3.5);
        album.addSong("ThunderStruck",5.0);
        // add Album-1 in albumArrayList
        albumArrayList.add(album);

        // Album-1 with title and Artist
        album = new Album("Album_2","Eminem");
        // adding song inside Album-2
        album.addSong("Rap god",4.5);
        album.addSong("Not Afraid",3.5);
        album.addSong("Lose yourself",6.5);
        // add Album-2 in albumArrayList
        albumArrayList.add(album);

        // LinkedList of Song (playList)
        LinkedList<Song> playList_1 = new LinkedList<>();
        albumArrayList.get(0).addToPlayList("TNT", playList_1);
        albumArrayList.get(0).addToPlayList("Highway", playList_1);
        albumArrayList.get(1).addToPlayList("Rap god", playList_1);
        albumArrayList.get(1).addToPlayList("Lose yourself", playList_1);

        // play(playList_1); method to play song of playList
        play(playList_1);
    }

    // to play song available in playList
    private static void play(LinkedList<Song> playList) {

        // to take input from user
        Scanner scanner = new Scanner(System.in);

        // by default assigned value
        boolean quit = false;
        boolean forward = true;

        // list iterator of song
        ListIterator<Song> listIterator = playList.listIterator();

        // if playList is empty
        if (playList.isEmpty()){
            System.out.println("This PlayList has no Song");
        }else {
            System.out.println();
            // if playList is not empty, then show current playing song
            System.out.println("Now playing "+listIterator.next().toString());
            // print menu for user interaction
            printMenu();
        }

        while (!quit){
            int action = scanner.nextInt();
            scanner.nextLine();

            switch (action){

                case 0:
                    System.out.println("Playlist complete");
                    quit = true;
                    break;
                case 1:
                    if (!forward){
                        if (listIterator.hasNext()){
                            listIterator.next();
                        }
                        forward = true;
                    }

                  if (listIterator.hasNext()){
                      System.out.println("Now playing "+listIterator.next().toString());
                  }else {
                      System.out.println("No Song Available. Reached to the End of the List");
                      forward = false;
                  }
                  break;

                case 2:
                    if (forward){
                        if (listIterator.hasPrevious()){
                            listIterator.previous();
                        }
                        forward = false;
                    }

                    if (listIterator.hasPrevious()){
                        System.out.println("Now playing "+listIterator.previous().toString());
                    }else {
                        System.out.println("We are at the First Song");
                        forward = false;
                    }
                    break;

                case 3:
                    if (forward){
                        if (listIterator.hasPrevious()){
                            System.out.println("Now Playing "+ listIterator.previous().toString());
                            forward = false;
                        }else {
                            System.out.println("We are at the Start of the List");
                        }
                    }else {
                        if (listIterator.hasNext()){
                            System.out.println("Now Playing "+ listIterator.next().toString());
                            forward = true;
                        }else {
                            System.out.println("We have Reached to the end of List");
                        }
                    }
                    break;

                case 4:
                    printList(playList);
                    break;
                case 5:
                    printMenu();
                    break;
                case 6:
                    if (!playList.isEmpty()){
                        listIterator.remove();

                        if (listIterator.hasNext()){
                            System.out.println("Now Playing "+listIterator.next().toString());
                        }else {
                            if (listIterator.hasPrevious()){
                                System.out.println("Now Playing "+ listIterator.previous().toString());
                            }
                        }
                    }
            }
        }
    }

    // options for user input
    private static void printMenu(){
        System.out.println("Available Options\n press");
        System.out.println("""
                0 - to quite
                1 - to play next song
                2 - to play previous song
                3 - to replay the current song
                4 - list of all song
                5 - print all available options
                6 - delete current song""");
    }

    // to print list of playList
    private static void printList(LinkedList<Song> playList){

        Iterator<Song> iterator = playList.iterator();
        System.out.println("-------------");

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

        System.out.println("----------------");
    }
}