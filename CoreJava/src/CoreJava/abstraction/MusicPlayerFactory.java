package CoreJava.abstraction;

public class MusicPlayerFactory {
	
	public static MusicPlayer createMusicPlayer(int n) {
		
		switch(n) {
		case 1: return new SpotifyPlayer();
		
		default: return new YoutubeMusicPlayer();
		}
	}

}
