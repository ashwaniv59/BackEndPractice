package practice_ser_deser;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable{
	String name;
	int level;
	long score;
	int life;
	
	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}

public class Runn_Ser1 {

	public static void main(String[] args) throws IOException {
		NFSGame user1Obj=new NFSGame("Ashwani",10,555555,2);
		FileOutputStream fOut=new FileOutputStream("./f.txt");
		ObjectOutputStream oOut=new ObjectOutputStream(fOut);
		oOut.writeObject(user1Obj);
	}

}
