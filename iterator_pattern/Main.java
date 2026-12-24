import java.util.*;

class Video {
    String title;
    public Video(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

}


interface PlaylistIterator {
    boolean hasNext();
    Video next();
}

// Concrete Iterator
class YoutubePlaylistIterator implements PlaylistIterator {
    private List<Video> videos;
    private int position;

    public YoutubePlaylistIterator(List<Video> videos) {
        this.videos = videos;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < videos.size();
    }

    @Override
    public Video next() {
        return hasNext() ? videos.get(position++) : null;
    }
}

// Iterable interface
interface Playlist {
    PlaylistIterator createIterator();
}

class YoutubePlaylist implements Playlist {
    private List<Video> videos;

    public YoutubePlaylist() {
        this.videos = new ArrayList<>();
    }

    public void addVideo(Video video) {
        videos.add(video);
    }

    public List<Video> getVideos() {
        return videos;
    }

    @Override
    public PlaylistIterator createIterator() {
        return new YoutubePlaylistIterator(videos);
    }
}



public class Main{
    public static void main(String[] args) {
        YoutubePlaylist playlist = new YoutubePlaylist();
        playlist.addVideo(new Video("LLD Tutorial"));
        playlist.addVideo(new Video("System Design Basics"));

        // for (Video video : playlist.getVideos()) {
        //     System.out.println(video.getTitle());
        // }

        PlaylistIterator iterator = playlist.createIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next().getTitle());
        }
    }
}