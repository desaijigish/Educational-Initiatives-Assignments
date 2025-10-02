package Exercise1.Structural.Test_Case_1;

public class Mp4Adapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedPlayer;

    public Mp4Adapter() {
        advancedPlayer = new Mp4Player();
    }

    public void play(String fileName) {
        advancedPlayer.playMp4(fileName);
    }
}
