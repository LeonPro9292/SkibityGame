package SkibityGame;
import java.util.ArrayList;
public class SpeakerMan {
	private String nickname;
	private int boostsLeft;

	public SpeakerMan(String nickname,int boostsLeft) {
		this.nickname=nickname;
		this.boostsLeft=boostsLeft;
	}

	public void boostSquad(ArrayList<Cameraman>squad) {
		if(boostsLeft==0) {
			System.out.println("No boosts left");
			return;
		}
		else {
			for (Cameraman c: squad) {
				c.boostDamage(c.getDamage() + 2);
				
			}
			boostsLeft = boostsLeft -1;
			
		}

	}
}
