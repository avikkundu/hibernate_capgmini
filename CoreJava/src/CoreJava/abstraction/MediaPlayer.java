package CoreJava.abstraction;

public class MediaPlayer {
	
	private MusicPlayer player;

	public MusicPlayer getPlayer() {
		return player;
	}

	public void setPlayer(MusicPlayer player) {
		this.player = player;
	}
	
	public static void main(String[] args) {
		MediaPlayer driver=new MediaPlayer();
		driver.setPlayer(MusicPlayerFactory.createMusicPlayer(1));
		driver.player.play();
		driver.player.pause();
		driver.player.stop();
		driver.setPlayer(MusicPlayerFactory.createMusicPlayer(2));
		driver.player.play();
		driver.player.pause();
		driver.player.stop();
		
	}
	
	

}
