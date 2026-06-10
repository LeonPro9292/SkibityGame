package SkibityGame;
import java.util.ArrayList;
public class ToiletBoss {
private String name;
private int hp;

public ToiletBoss(String name, int hp) {
	this.name=name;
	this.hp=hp;
}
public int takeSquadAttack(ArrayList<Cameraman>squad) {
	int total=0;
	
	
	for (int i =0; i <= squad.size(); i++) {
		total += squad.get(i).attack();
	}
	
	hp=hp-total;
	return total;
	
}
public int getHp() {
	return hp;
}
}
