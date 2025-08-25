package com.fiducia.serialization;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Run1_ser {

	public static void main(String[] args) throws Throwable {
		CandyCrushGameTest user1 = new CandyCrushGameTest("Vaishali", 40, 80000l, 2);
		
		FileOutputStream fout = new FileOutputStream("./src/test/resources/serial.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fout);
		oos.writeObject(user1);
		System.out.println("serialized");
	}

}
