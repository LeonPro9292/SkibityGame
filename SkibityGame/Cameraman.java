package SkibityGame;

public class Cameraman {
private String name;
private int hp;
private int damage;

public Cameraman(String name, int hp, int damage) {
	this.name=name;
	this.hp=hp;
	this.damage=damage;
}
public int attack() {
	if (name == "Cam-1") {
		return damage + 10;
	}
	else {
		return damage+3;
	}
}
public void boostDamage(int amount) {
	damage=amount;
}
public String getName() {
	return name;
}
public int getDamage() {
	return damage;
}





}
