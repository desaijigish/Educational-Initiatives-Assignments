package Exercise1.Structural.Test_Case_1;

public class AudioPlayer implements MediaPlayer {
    private MediaPlayer mp3Player = new Mp3Player();

    public void play(String fileName) {
        if (fileName.endsWith(".mp3")) {
            mp3Player.play(fileName);
        } else if (fileName.endsWith(".mp4")) {
            Mp4Adapter adapter = new Mp4Adapter();
            adapter.play(fileName);
        } else {
            System.out.println("Invalid media format: " + fileName);
        }
    }
}
