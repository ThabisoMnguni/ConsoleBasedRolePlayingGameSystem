import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.NoSuchElementException; // For file reading

/**
 * Represents the player in the game.
 * <p>
 * This class holds all player data, including name, level, experience,
 * and the master list of all quests. It also handles loading quests
 * from a file and managing quest state (accepting, completing).
 */
public class Player {
	private String name;
	private int level;
	private int exp;
	ArrayList<Quest> quests; // Master list of all quests
	
	/**
	 * Constructs a new Player.
	 * Initializes level to 1, exp to 0, and loads all quests from the file.
	 *
	 * @param name The player's chosen name.
	 */
	public Player(String name) {
		this.name = name;
		this.level = 1;
		this.exp = 0;
		loadQuests(); // Load all quests on creation
	}
	
	/**
	 * Loads all quests from the `main_quests.txt` data file.
	 * This method populates the master 'quests' list.
	 */
	private void loadQuests() {
		quests = new ArrayList<Quest>();
		File file = new File("./data/main_quests.txt");
		
		try(Scanner scan = new Scanner(file)){
			while(scan.hasNextLine()) {
				String line = scan.nextLine();
				
				// Skip empty lines
				if(line == null || line.trim().isEmpty()) {
					continue; 
				}
				
				try {
					StringTokenizer token = new StringTokenizer(line, "|");
					
					int id = Integer.parseInt(token.nextToken().trim());
					String name = token.nextToken().trim();
					String desc = token.nextToken().trim();
					int reward = Integer.parseInt(token.nextToken().trim());
					String rewardItem = token.nextToken().trim();
					int chapterNumber = Integer.parseInt(token.nextToken().trim());
					
					StoryQuest q = new StoryQuest(id, name, desc, reward, rewardItem, chapterNumber);
					this.addQuest(q);
					
				} catch (NoSuchElementException | NumberFormatException e) {
					System.err.println("Failed to parse quest line: " + line);
					System.err.println("Error: " + e.getMessage());
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("CRITICAL: FAILED TO LOAD QUESTS FROM FILE.");
			e.printStackTrace();
		}
	}
	
	/**
	 * Checks if the player's EXP is high enough to level up.
	 * If so, increments level and resets EXP.
	 */
	public void levelUp() {
		if(this.exp >= 1000) {
			this.level++;
			this.exp = 0; // Or this.exp -= 1000;
			System.out.println("Congratulations, you've reached level " + this.level + "!");
		}
	}
	
	/**
	 * Generates a string of all quests (for display).
	 * Note: This shows ALL quests, not just available ones.
	 *
	 * @return A formatted string of all quests in the master list.
	 */
	public String showQuests() {
		if (quests == null || quests.isEmpty()) {
			return "No quests found.";
		}
		
		StringBuilder questList = new StringBuilder("=== All Quests ===\n\n");
		for (Quest q : quests) {
			questList.append(q.displayInfo()).append("\n----------------------\n");
		}
		return questList.toString();
	}
	
	/**
	 * Generates a string of the player's current stats and active quests.
	 * @return A formatted string for display.
	 */
	public String showPlayerInfo() {
		StringBuilder s = new StringBuilder();
		s.append("Player: ").append(this.name).append("\n");
		s.append("Level: ").append(this.level).append("\n");
		s.append("EXP: ").append(this.exp).append("\n");
		
		ArrayList<Quest> active = getActiveQuests();
		
		s.append("\n--- Active Quests ---\n");
		if(active.isEmpty()) {
			s.append("No quests accepted as of yet.\n");
		} else {
			for(Quest a : active) {
				s.append(a.displayInfo()).append("\n");
			}
		}
		return s.toString();
	}

	/**
	 * Adds a quest to the master quest list.
	 * @param q The Quest to add.
	 */
	public void addQuest(Quest q) {
		if (quests == null) {
			quests = new ArrayList<>();
		}
		quests.add(q);
	}
	
	/**
	 * Finds and returns a Quest from the master list by its ID.
	 *
	 * @param id The unique ID of the quest.
	 * @return The Quest object, or null if not found.
	 */
	public Quest getQuest(int id) {
		if (quests == null) return null;
		
		for(Quest q : quests) {
			if(q.getQuestID() == id) {
				return q; // Found it
			}
		}
		return null; // Not found
	}
	
	/**
	 * Marks a quest as complete, adds EXP, and checks for level up.
	 * @param questID The ID of the quest to complete.
	 */
	public void completeQuest(int questID) {
		Quest q = getQuest(questID); // Find the quest first
		
		if (q != null) {
			if (!q.isAccepted()) {
				System.err.println("You can't complete a quest you haven't accepted!");
				return;
			}
			if (q.isComplete()) {
				System.err.println("You have already completed this quest.");
				return;
			}
			
			q.setComplete(true);
			q.setAccepted(false); // No longer "active"
			exp += q.getReward();
			System.out.println("Quest complete: " + q.displayInfo());
			levelUp();
		} else {
			System.err.println("Cannot complete unknown quest ID: " + questID);
		}
	}
	
	/**
	 * Marks a quest as accepted (active).
	 * @param questID The ID of the quest to accept.
	 */
	public void acceptQuest(int questID) {
		// --- THIS IS THE CRITICAL FIX ---
		// quests.get(questID).setAccepted(true); // <-- This was the bug
		
		Quest q = getQuest(questID); // Find the quest by its ID
		
		if (q != null) {
			if (q.isAccepted()) {
				System.out.println("You have already accepted this quest.");
			} else if (q.isComplete()) {
				System.out.println("You have already completed this quest.");
			} else {
				q.setAccepted(true);
				System.out.println("Quest accepted: " + q.displayInfo());
			}
		} else {
			System.err.println("Invalid Quest ID: " + questID);
		}
	}
	
	/**
	 * Gets a list of all quests that the player has accepted and are not complete.
	 * @return A new ArrayList containing only the active quests.
	 */

	
	public ArrayList<Quest> getActiveQuests(){
		ArrayList<Quest> active = new ArrayList<>();
		if (this.quests != null) {
			for(Quest q : this.quests) {
				if(q.isAccepted() && !q.isComplete()) {
					active.add(q);
				}
			}
		}
		return active;
	}
	
	/**
	 * Gets a list of all quests that the player has completed.
	 * @return A new ArrayList containing only the completed quests.
	 */
	public ArrayList<Quest> getCompleteQuests(){
		ArrayList<Quest> complete = new ArrayList<Quest>();
		if (this.quests != null) {
			for(Quest q : this.quests) {
				// --- THIS IS THE LOGIC FIX ---
				// if(q.isAccepted()) { // <-- This was the bug
				if(q.isComplete()) { // Assumes Quest class has isComplete()
					complete.add(q);
				}
			}
		}
		return complete;
	}
	
	// --- Standard Getters and Setters ---

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	/**
	 * Gets the master list of all quests.
	 * @return ArrayList of all Quests.
	 */
	public ArrayList<Quest> getQuests() {
		return quests;
	}

	/**
	 * Sets the master list of all quests.
	 * @param quests The new master list.
	 */
	public void setQuests(ArrayList<Quest> quests) {
		this.quests = quests;
	}
}