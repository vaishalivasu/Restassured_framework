package com.fiducia.serialization;

import java.io.Serializable;

public class CandyCrushGameTest implements Serializable{

	String name;
	int level;
	long score;
	int life;
	public CandyCrushGameTest(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}

