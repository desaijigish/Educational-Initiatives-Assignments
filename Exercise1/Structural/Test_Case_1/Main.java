package Exercise1.Structural.Test_Case_1;

public class Main {
    public static void main(String[] args) {
        AudioPlayer player = new AudioPlayer();

        player.play("song1.mp3");
        player.play("movie.mp4");
        player.play("file.txt");
    }
}
