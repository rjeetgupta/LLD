
interface VideoQuality {
    void load(String title);
}

class SDQuality implements VideoQuality {
    @Override
    public void load(String title) {
        System.out.println("Streaming " + title + " in SD quality.");
    }
}

class HDQuality implements VideoQuality {
    @Override
    public void load(String title) {
        System.out.println("Streaming " + title + " in HD quality.");
    }
}

class UltraHDQuality implements VideoQuality {
    @Override
    public void load(String title) {
        System.out.println("Streaming " + title + " in Ultra HD quality.");
    }
}

abstract class VideoPlayer {
    protected VideoQuality videoQuality;

    public VideoPlayer(VideoQuality videoQuality) {
        this.videoQuality = videoQuality;
    }

    public abstract void play(String title);
}

class WebPlayer extends VideoPlayer {
    public WebPlayer(VideoQuality videoQuality) {
        super(videoQuality);
    }

    @Override
    public void play(String title) {
        System.out.println("Playing video on Web Player.");
        videoQuality.load(title);
    }
}


class MobilePlayer extends VideoPlayer {
    public MobilePlayer(VideoQuality videoQuality) {
        super(videoQuality);
    }

    @Override
    public void play(String title) {
        System.out.println("Playing video on Mobile Player.");
        videoQuality.load(title);
    }
}


public class Main {
    public static void main(String[] args) {

        VideoPlayer webPlayerSD = new WebPlayer(new SDQuality());
        webPlayerSD.play("Nature Documentary");

        VideoPlayer mobilePlayerHD = new MobilePlayer(new HDQuality());
        mobilePlayerHD.play("Action Movie");

        VideoPlayer webPlayerUltraHD = new WebPlayer(new UltraHDQuality());
        webPlayerUltraHD.play("Sci-Fi Series");
    }
}