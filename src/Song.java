public class Song {

    // instance variable
    String title;
    double duration;

    // parameterize constructor
    public Song(String title, double duration) {
        this.title = title;
        this.duration = duration;
    }

    // empty constructor
    public Song() {

    }

    // getters and setters method
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    // toString() method to return title & duration
    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", duration=" + duration +
                '}';
    }
}
