/**
 * Represents a single quest within the game.
 * <p>
 * This class stores all data related to a quest, including its ID, 
 * title, description, rewards (EXP and item), and its current state 
 * (accepted, complete).
 */
public class Quest {

	private int questID;
	private String title;
	private String description;
	private int reward; // EXP reward
	private String itemReward;
	public boolean isComplete() {
		return isComplete;
	}

	private boolean isComplete;
	private boolean accepted;
	
	/**
	 * Constructs a new Quest with its initial properties.
	 * By default, a new quest is not accepted and not complete.
	 *
	 * @param id          The unique numerical ID for the quest.
	 * @param title       The name of the quest.
	 * @param description A short description of the quest's objective.
	 * @param reward      The amount of EXP awarded for completion.
	 * @param itemReward  The name of the item awarded for completion (can be null or empty).
	 */
	public Quest(int id, String title, String description, int reward, String itemReward) {
		this.questID = id;
		this.title = title;
		this.description = description;
		this.reward = reward;
		this.isComplete = false;
		this.accepted = false;
		this.itemReward = itemReward;
	}
	
	/**
	 * Gets the quest's unique ID.
	 * @return The numerical ID.
	 */
	public int getQuestID() {
		return questID;
	}

	/**
	 * Sets the quest's unique ID.
	 * @param questID The new ID for the quest.
	 */
	public void setQuestID(int questID) {
		this.questID = questID;
	}
	
	/**
	 * Gets the quest's EXP reward.
	 * @return The amount of EXP.
	 */
	public int getReward() {
		return reward;
	}

	/**
	 * Sets the quest's title.
	 * @param title The new title.
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Sets the quest's description.
	 * @param description The new description.
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Sets the quest's EXP reward.
	 * @param reward The new EXP amount.
	 */
	public void setReward(int reward) {
		this.reward = reward;
	}

	/**
	 * Sets the completion status of the quest.
	 * @param isComplete True to mark as complete, false as incomplete.
	 */
	public void setComplete(boolean isComplete) {
		this.isComplete = isComplete;
	}

	/**
	 * Generates a formatted string containing the quest's details.
	 * This includes title, description, rewards, status, and ID.
	 *
	 * @return A formatted string for display to the player.
	 */
	public String displayInfo() {
		String info = "";
		String status = "";
		
		if (this.isComplete) {
			status = "Complete";
		} else if (this.accepted) {
			status = "In Progress"; // Added a bit more detail
		} else {
			status = "Not Accepted";
		}

		info += this.title + "\nDescription: " + this.description + "\nReward: " + this.reward + "XP";
		
		
		// Only show the item reward if one exists
		if (this.itemReward != null && !this.itemReward.isEmpty()) {
			info += "\nItem Reward: " + this.itemReward;
		}
		
		info += "\nStatus: " + status + "\nQuest ID: " + (this.questID);
		return info;
	}

	/**
	 * Checks if the quest is currently accepted by the player.
	 * @return True if the quest is accepted, false otherwise.
	 */
	public boolean isAccepted() {
		return accepted;
	}

	/**
	 * Sets the accepted status of the quest.
	 * This is used when a player accepts a quest or completes it.
	 *
	 * @param accepted True to mark as accepted, false otherwise.
	 */
	public void setAccepted(boolean accepted) {
		this.accepted = accepted;
	}
}