package CoreJava;

class WAV1 {

	public void chat() {
		System.out.println("chatting mode on!");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class WAV2 extends WAV1{

	public void status() {
		System.out.println("status mode on!");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

public class WAV3 extends WAV2 {

	public void metaAi() {
		System.out.println("Meta AI mode on!");
	}
	public static void main(String[] args) {
		WAV1 ob=new WAV1();
		ob.chat();
		WAV2 ob2=new WAV2();
		ob2.status();
		ob2.chat();
		WAV3 ob3=new WAV3();
		ob3.status();
		ob3.chat();
        ob3.metaAi();
	}

}

