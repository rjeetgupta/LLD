

interface VideoDownloader {
    String downloadVideo(String videoUrl);
}

class RealVideoDownloader implements VideoDownloader {
    @Override
    public String downloadVideo(String videoUrl) {
        // Simulate downloading the video
        System.out.println("Downloading video from: " + videoUrl);
        return "Video content from " + videoUrl;
    }
}

class CacheVideoDownloader implements VideoDownloader {
    private RealVideoDownloader realVideoDownloader;
    private Map<String, String> cache;

    public CacheVideoDownloader() {
        this.realVideoDownloader = new RealVideoDownloader();
        this.cache = new HashMap<>();
    }

    @Override
    public String downloadVideo(String videoUrl) {
        if (cache.containsKey(videoUrl)) {
            System.out.println("Fetching video from cache: " + videoUrl);
            return cache.get(videoUrl);
        }

        System.out.println("Cache miss. Downloading video from: " + videoUrl);
        String video = realVideoDownloader.downloadVideo(videoUrl);
        cache.put(videoUrl, video);
        return video;
    }
}


public class Main {
    public static void main(String[] args) {

    }
}