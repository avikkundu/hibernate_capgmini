package CoreJava.abstraction;

public class YoutubeMusicPlayer implements MusicPlayer{

	@Override
	public void play() {
	     System.out.println("Youtube music player on!");
		
	}

	@Override
	public void pause() {
		System.out.println("Youtube music player paused !");
		
	}

	@Override
	public void stop() {
		System.out.println("Youtube music player stopped");
		
	}

}
