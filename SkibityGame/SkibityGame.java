package SkibityGame;
import java.util.Scanner;
import java.util.ArrayList;
public class SkibityGame {
public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	
	ToiletBoss boss = new ToiletBoss("Giga Skibidi",120);

	ArrayList<Cameraman> squad = new ArrayList<>();
	squad.add(new Cameraman("Cam-1",30,8));
	squad.add(new Cameraman("Cam-2",25,7));
	
	SpeakerMan dj = new SpeakerMan("DJ Boom",2);
	System.out.println("SKIBIDI TOILET BATTLE");
	System.out.println("How many rounds?");
	int choice=scan.nextInt();
	scan.nextLine();
	
	for (int r = 1;r <= r; r++) {
		System.out.println("\nRound "+r);
		System.out.println("Boss HP: "+ boss.getHp());
		
		System.out.println("1) Attack 2) Boost 3) Recruit");
		int choice1=scan.nextInt();
		scan.nextLine();
		
		
		if (choice1 ==1) {
			int dammage = boss.takeSquadAttack(squad);
			System.out.println("SpeakerMan boosted the squad!");
		}
		else if (choice1 ==2) {
			dj.boostSquad(squad);
			System.out.println("SpeakerMan boosted the squad!");
		}
		else if (choice1==3) {
			System.out.println("Name for new Cameraman: ");
			String name = scan.nextLine();
			Cameraman newGuy = new Cameraman("name",20,6);
			squad.add(newGuy);
		}
		if (boss.getHp() <=0) {
			System.out.println("YOU WIN! The toilet has been defeated.");
			break;
		}
		
	}
	System.out.println("Game over.");
	scan.close();
}
}
