package com.fiducia.serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Run1_Deserial {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("./src/test/resources/serial.txt");
		
		ObjectInputStream ois = new ObjectInputStream(fis);
		CandyCrushGameTest user= (CandyCrushGameTest) ois.readObject();
		
		System.out.println(user.name);
		System.out.println(user.level);
		System.out.println(user.life);
		System.out.println(user.score);
	}

}
