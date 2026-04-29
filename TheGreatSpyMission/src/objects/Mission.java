package objects;

import java.util.Random;
import java.util.Scanner;

public class Mission {
	
	// i know this file is large, i fear it too
	
	private Spies[] spyList;
	private int[] codeList;
	private Boss bossGuy;
	private Rooms[] roomList;
	private String[] nameList = {"Gilbert jr.","Humbert","Heinrich","Tiberius","Amalia","Ebenezer","Albert","Khayman","lisa","Larry","Boris","Billy","Mistress Sneak","Edgar","Quandalano Big man Gooblesquibbins","Mr. Secret","Gabriel","Roscoe","The color red","John Agent","Zoro","The obelisk","solid snake","liquid snake","gas snake","Dr. Dan","Evil Mad Scientist Steve", "Marketable Plushie","..."};
	// you have your spy list (contains the first 10 spies), codeList (correct code), the boss, list of rooms, and all the names you could ever dream of
	
	
	
	// empty constructor because of the fields needed
	public Mission(){
		
	}
	
	// gets the spy and guard, gets strength, adds randomness, pits them against each other, finds who wins and returns t or f
	public static boolean battle(Spies spy, Guards guard) {
		
		Random rand = new Random();
		
		int spyStr = spy.getPhysical()+rand.nextInt(1,8);
		int guardStr = guard.getPhysical()+rand.nextInt(1,8);
		
		while (spyStr==guardStr) {
			spyStr = spy.getPhysical()+rand.nextInt(1,8);
			guardStr = guard.getPhysical()+rand.nextInt(1,8);
		}
		if (spyStr>guardStr) {
			return true;
		}
		else {
			return false;
		}
		
		
	}
	
	
	// exact same as battle but with perception and stealth
	public static boolean sneak(Spies spy, Guards guard) {
		
		Random rand = new Random();
		
		int spyStl = spy.getStealth()+rand.nextInt(1,8);
		int guardPer = guard.getPerception()+rand.nextInt(1,8);
		
		while (spyStl==guardPer) {
			spyStl = spy.getStealth()+rand.nextInt(1,8);
			guardPer = guard.getPerception()+rand.nextInt(1,8);
		}
		if (spyStl>guardPer) {
			return true;
		}
		else {
			return false;
		}
		
		
	}
	
	// this one compares dex with perception
	public static boolean pickpocket(Spies spy, Guards guard) {
	
	Random rand = new Random();
	
	int spyDex = spy.getDex()+rand.nextInt(1,8);
	int guardPer = guard.getPerception()+rand.nextInt(1,8);
	
	while (spyDex==guardPer) {
		spyDex = spy.getDex()+rand.nextInt(1,8);
		guardPer = guard.getPerception()+rand.nextInt(1,8);
	}
	if (spyDex>guardPer) {
		return true;
	}
	else {
		return false;
	}
	
	
}
	
	// initializes all variables and fills all fields with new objects
	public void initialize() {
		
		Random rand = new Random();
		int randNameIndex;
		int randStr;
		int randPer;
		this.codeList = new int[5];
		this.roomList = new Rooms[5];
		// rooms
		for (int i = 0; i<5; i++) {
			// also doubles as codelist constructor
			this.codeList[i] = rand.nextInt(0,10);
			randStr = rand.nextInt(1,7);
			randPer = rand.nextInt(1,7);
			randNameIndex = rand.nextInt(0,this.nameList.length);
			this.roomList[i] = new Rooms(this.codeList[i],new Guards(this.nameList[randNameIndex],randStr,randPer));
		}
		// spies
		this.spyList = new Spies[10];
		for (int i = 0; i<spyList.length; i++) {
			int coinflip = rand.nextInt(0,9);
			randStr = rand.nextInt(1,7);
			randPer = rand.nextInt(1,7);
			randNameIndex = rand.nextInt(0,this.nameList.length);
			boolean dead;
			// 1/10 chance for the spy to be dead on arrival, this is just to be funny
			if (coinflip == 0)
				dead = true;
			else
				dead = false;
			this.spyList[i] = new Spies(this.nameList[randNameIndex],randStr,randPer,dead);
		}
		
	}
	// displays the spies available to you in order, showing stats and if they are dead or not
	public void printSpyList() {
		System.out.println("List of spies:");
		String message;
		int counter = 1;
		for (Spies spy : this.spyList) {
			if (spy.isDead())
				message = "dead";
			else
				message = "Ready for the Mission.";
			System.out.println(counter+". "+spy.getName()+":\tStrength:"+spy.getPhysical()+"\tDexterity:"+spy.getDex()+"\tStealth:"+spy.getStealth()+"\tStatus: "+message+"\n");
			counter++;
		}
	}
	
	
	// goes through a room and its sequence
	public int roomCrawl(Spies spy, Rooms room, Scanner inn) {
		
		Guards guard = room.getGuard();
		int codePiece = room.getCode();
		
		// displays stats
		System.out.println("Spy stats: "+"Strength: "+spy.getPhysical()+" Dex: "+spy.getDex()+" Stealth: "+spy.getStealth());
		System.out.println("Guard stats: "+"Strength: "+guard.getPhysical()+" Perception: "+guard.getPerception());
		System.out.println("Attack (a), Sneak (s), pickpocket (p)");
		String answer = inn.nextLine();
		// gets a mode of attack and uses the correct method
		while (!(answer.equals("a")||answer.equals("s")||answer.equals("p"))) {
			System.out.println("Attack (a), Sneak (s), pickpocket (p)");
			answer = inn.nextLine();
		}
		boolean win = false;
		if (answer.equals("a")) {
			win = battle(spy,guard);
		}
		else if (answer.equals("s")) {
			win = sneak(spy,guard);
		}
		else {
			win = pickpocket(spy,guard);
		}
		// returns code piece or gives you 10 which will be checked later since the code piece can never be 10 on generation
		if (win) {
			System.out.println("You did it! Code piece is: "+codePiece);
			return codePiece;
		}
		else {
			System.out.println("boo hoo! You dont get the code piece.");
			return 10;
		}
	}
	// runs all 5 rooms, main gameplay
	public int[] roomLoop(Spies spy1, Spies spy2, Spies spy3, Scanner inn) {
		
		int[] gottenCodes = new int[5];
		for (int i = 0; i<this.roomList.length; i++) {
			Spies chosenOne;
			Rooms nextRoom = this.roomList[i];
			System.out.println("This room's code is guarded by "+nextRoom.getGuard().getName()+", who has "+nextRoom.getGuard().getPhysical()+" Strength and "+nextRoom.getGuard().getPerception()+" perception.");
			// displays stats, asks for a spy
			System.out.println("Choose your spy for the next room ahead:\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
			String answer = inn.nextLine();
			// checks which spy you picked
			while (!(answer.equals("1")||answer.equals("2")||answer.equals("3"))) {
				System.out.println("Choose your spy for the next room ahead:\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
				answer = inn.nextLine();
			}
			if (answer.equals("1")) {
				chosenOne = spy1;
			}
			else if (answer.equals("2")) {
				chosenOne = spy2;
			}
			else {
				chosenOne = spy3;
			}
			// gets each code from each room
			gottenCodes[i] = roomCrawl(chosenOne,this.roomList[i], inn);
			
		}
		return gottenCodes; // gives all the codes you got
		
		
	}
	// final sequence
	public boolean codeBreaker(Spies spy1, Spies spy2, Spies spy3, int[] code, Scanner inn) {
		System.out.println("Now let's check your codes...");
		int codeCount = 0;
		// checks codes, if it finds a 10 then you dont have all the codes, counter used later
		for (int codes : code) {
			if (codes != 10)
				codeCount++;
			if (codeCount>4) {
				System.out.println("You got all the codes! You input them into the launch port and \nstop the nukes from destroying everything. Full code: "+this.codeList[0]+this.codeList[1]+this.codeList[2]+this.codeList[3]+this.codeList[4]);
				return true;
			}
		}
		System.out.println("You couldn't get all the codes, you'll have to beat the boss to get the full code.)");
		// if you have 3 or more codes then the boss is easier
		if (codeCount>=3) {
			this.bossGuy = new Boss("Gilbert",999,20,4);
		}
		else {
			this.bossGuy = new Boss("Gilbert",999,28,4);// strength isnt used on this guy so why not max his strength
		}
		
		// initiates bossfight, returns outcome
		return bossFight(spy1,spy2,spy3, inn);
		
	}
	
	public boolean bossFight(Spies spy1, Spies spy2, Spies spy3, Scanner inn) {
		
		Spies spyFirst;
		Spies spySecond;
		Spies spyLast;
		System.out.println("You face up against the boss, "+this.bossGuy.getName()+", who has the codes to stop the nukes. \nYou will send your agents after him one by one, and they will do damage to him. deplete his "+this.bossGuy.getHealth()+" health and you win, \n but if you don't kill him, he will kill each of your agents, unless they're able to escape. Good luck.");
		System.out.println("Who's up first?:\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
		String answer = inn.nextLine();
		// choose order of spies to fight him, will rotate when all spies are through
		// would have implemented a queue, but that is too much code for too little return
		while (!(answer.equals("1")||answer.equals("2")||answer.equals("3"))) {
			System.out.println("Who's up first?:\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
			answer = inn.nextLine();
		}
		if (answer.equals("1")) {
			spyFirst = spy1;
		}
		else if (answer.equals("2")) {
			spyFirst = spy2;
		}
		else {
			spyFirst = spy3;
		}
		// checks for repeat answers on the next one
		String previousAnswer = answer;
		System.out.println("Who's up Next?(don't repick a spy):\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
		answer = inn.nextLine();
		while ((!(answer.equals("1")||answer.equals("2")||answer.equals("3")))||answer.equals(previousAnswer)) {
			System.out.println("Who's up Next(don't repick a spy)?:\t"+spy1.getName()+"(type 1),"+spy2.getName()+"(type 2),"+spy3.getName()+"(type 3)");
			answer = inn.nextLine();
		}
		if (answer.equals("1")) {
			spySecond = spy1;
		}
		else if (answer.equals("2")) {
			spySecond = spy2;
		}
		else {
			spySecond = spy3;
		}
		// checks which spy is left
		String previousAnswer2 = answer;
		if (previousAnswer.equals("1")) {
			if (previousAnswer2.equals("2")) {
				spyLast = spy3;
			}
			else {
				spyLast = spy2;
			}
		}
		else if (previousAnswer.equals("2")) {
			if (previousAnswer2.equals("1")) {
				spyLast = spy3;
			}
			else {
				spyLast = spy1;
			}
		}
		else {
			if (previousAnswer2.equals("2")) {
				spyLast = spy1;
			}
			else {
				spyLast = spy2;
			}
		}
		System.out.println("That means the last spy is "+spyLast.getName()+". Let the battle begin!");
		
		boolean end = false;
		Random rand = new Random();
		int spy1Dmg;
		int spy2Dmg;
		int spy3Dmg;
		boolean won = false;
		
		
		// while loop ends on the return function so no need to end it with a variable
		while(true) {
			
			// split between all spies
			if (!spyFirst.isDead()) {
				// calculate damage
				spy1Dmg = spyFirst.getPhysical()+rand.nextInt(1,7);
				this.bossGuy.setHealth(this.bossGuy.getHealth()-spy1Dmg); // takes off health
				if (this.bossGuy.getHealth()<=0) {
					this.bossGuy.setHealth(0); // sets it back to 0 for convenience, when displaying health
					end = true; // if its 0 or below then you won
				}
				System.out.println(spyFirst.getName()+" Attacks! and does "+spy1Dmg+" damage to "+this.bossGuy.getName()+" setting his health to "+this.bossGuy.getHealth()+".");
				
				// if the spy is sneaky enough then they can escape to come back for more
				won = sneak(spyFirst,this.bossGuy);
				if (won) {
					System.out.println(spyFirst.getName()+" escapes!");
				}
				else {
					spyFirst.setDead(true);
					System.out.println(spyFirst.getName()+" can't escape and takes a fatal blow!"); // if not then dead
				}
			}
			// no need to check if everything ended with the first spy because if it looped then you didnt win
			// repeat of previous, redundant code? maybe. 
			if (!spySecond.isDead()&&!end) {
				spy2Dmg = spySecond.getPhysical()+rand.nextInt(1,7);
				this.bossGuy.setHealth(this.bossGuy.getHealth()-spy2Dmg);
				if (this.bossGuy.getHealth()<=0) {
					this.bossGuy.setHealth(0);
					end = true;
				}
				System.out.println(spySecond.getName()+" Attacks! and does "+spy2Dmg+" damage to "+this.bossGuy.getName()+" setting his health to "+this.bossGuy.getHealth()+".");
				
				won = sneak(spySecond,this.bossGuy);
				if (won) {
					System.out.println(spySecond.getName()+" escapes!");
				}
				else {
					spySecond.setDead(true);
					System.out.println(spySecond.getName()+" can't escape and takes a fatal blow!");
				}
			}
			if (!spyLast.isDead()&&!end) {
				spy3Dmg = spyLast.getPhysical()+rand.nextInt(1,7);
				this.bossGuy.setHealth(this.bossGuy.getHealth()-spy3Dmg);
				if (this.bossGuy.getHealth()<=0) {
					this.bossGuy.setHealth(0);
					end = true;
				}
				System.out.println(spyLast.getName()+" Attacks! and does "+spy3Dmg+" damage to "+this.bossGuy.getName()+" setting his health to "+this.bossGuy.getHealth()+".");
				won = sneak(spyLast,this.bossGuy);
				if (won) {
					System.out.println(spyLast.getName()+" escapes!");
				}
				else {
					spyLast.setDead(true);
					System.out.println(spyLast.getName()+" can't escape and takes a fatal blow!");
				}
			}
			// you win if health is zero
			if (this.bossGuy.getHealth()<=0) {
				System.out.println("You beat the boss and get the launch codes!");
				return true;
			}
			// if all your spies are dead then you lose
			else if (spyFirst.isDead()&&spySecond.isDead()&&spyLast.isDead()) {
				System.out.println("You Failed! All agents died!");
				return false;
			}
			
		}
	}
	
	public int[] intro(Scanner inn) {
		
		System.out.println("You are on a mission to steal launch codes from EVIL GUY INC. and save the world from nuclear disaster. \n Luckily, GOODY TWO SHOES LLC has provided 10 agents to choose on your mission, \n but you may only choose three. Choose wisely.");
		this.printSpyList();
		int spyFirst;
		int spySecond;
		int spyLast;
		
		
		// similar to picking order of spies to attack on the boss, this remembers your old answers and compares them
		// checks for the range and if the spy is dead or not
		System.out.println("Choose your agent (1-10)");
		int answer = inn.nextInt();
		while (!(answer>=1&&answer<=10&&this.spyList[answer-1].isDead()==false)) {
			System.out.println("You cant pick this one, choose another");
			System.out.println("Choose your agent (1-10)");
			answer = inn.nextInt();
		}
		spyFirst = answer-1; // the -1 is for the index
		
		int previousAnswer = answer;
		System.out.println("Choose your agent (1-10)");
		answer = inn.nextInt();
		while (!(answer>=1&&answer<=10&&answer!=previousAnswer&&this.spyList[answer-1].isDead()==false)) {
			System.out.println("You cant pick this one, choose another");
			System.out.println("Choose your agent (1-10)");
			answer = inn.nextInt();
		}
		spySecond = answer-1;
		
		int previousAnswer2 = answer;
		System.out.println("Choose your agent (1-10)");
		answer = inn.nextInt();
		while (!(answer>=1&&answer<=10&&answer!=previousAnswer&&answer!=previousAnswer2&&this.spyList[answer-1].isDead()==false)) {
			System.out.println("You cant pick this one, choose another");
			System.out.println("Choose your agent (1-10)");
			answer = inn.nextInt();
		}
		spyLast = answer-1;
		
		int[] newSpies = {spyFirst,spySecond,spyLast}; // returns your new spies
		return newSpies;
	}
	
	public void startGame() {
		// breath of fresh air compared to the chaos above
		// calls all the methods in a streamlined way
		
		boolean loop = true;
		Scanner inn = new Scanner(System.in); // i made sure to have this guy go to EVERY function so that there is only one
		while (loop) { // loop for repeat play
			this.initialize();
			int[] spyGuys = this.intro(inn);
			Spies spy1 = this.spyList[spyGuys[0]];
			Spies spy2 = this.spyList[spyGuys[1]];
			Spies spy3 = this.spyList[spyGuys[2]]; // sets up your new friends
			int[] theCodes = this.roomLoop(spy1, spy2, spy3, inn); // does roomLoop for the codes
			boolean win = codeBreaker(spy1, spy2, spy3, theCodes, inn); // starts final sequence
			
			// simple win lose screen 
			if (win) {
				System.out.println("You successfully stopped the end of the world and prevented nuclear fallout! Good job!");
			}
			else {
				System.out.println("You failed your mission, and the nukes were launched and sent the world into eternal night and hunger...");
			}
			// repeat play functionality
			System.out.println("do you want to play again? (y/n)");
			String repeat = inn.nextLine();
			if (repeat.equals("y")) {
				loop = true;
			}
			else {
				loop = false;
			}
		}
		// finally put inn to rest after all that
		inn.close();
	}

}
