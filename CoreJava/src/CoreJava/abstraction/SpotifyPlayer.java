package CoreJava.abstraction;

public class SpotifyPlayer implements MusicPlayer{

	
	@Override
	public void play() {
		System.out.println("Spotify playing");
		
	}

	@Override
	public void pause() {
		System.out.println("Spotify paused");
		
	}

	@Override
	public void stop() {
	   System.out.println("Spotify stopped");
		
	}

}
