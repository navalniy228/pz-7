import java.util.ArrayList;
import java.util.List;

public class VideoBlog {
    private String blogger;
    private List<Video> videos = new ArrayList<>();

    public VideoBlog(String blogger) {
        this.blogger = blogger;
    }

    public void addVideo(Video video) {
        videos.add(video);
    }

    public List<Video> getVideos() {
        return videos;
    }
}
