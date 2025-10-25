/**
 * Represents a quest that is part of the main story.
 * <p>
 * This class extends {@link Quest} to include a chapter number, 
 * allowing quests to be grouped by story progression.
 */
public class StoryQuest extends Quest {

	private int chapterNumber;
	
	/**
	 * Constructs a new StoryQuest.
	 *
	 * @param id          The unique numerical ID for the quest (from Quest).
	 * @param title       The name of the quest (from Quest).
	 * @param description A short description of the quest's objective (from Quest).
	 * @param reward      The amount of EXP awarded for completion (from Quest).
	 * @param itemReward  The name of the item awarded for completion (from Quest).
	 * @param number      The chapter number this quest belongs to.
	 */
	public StoryQuest(int id, String title, String description, int reward, String itemReward, int number) {
		super(id, title, description, reward, itemReward);
		this.chapterNumber = number;
	}
	
	/**
	 * Generates a formatted string containing the quest's details.
	 * <p>
	 * This method overrides the parent {@link Quest#displayInfo()} method
	 * to append the quest's chapter number to the end.
	 *
	 * @return A formatted string with all quest details, including the chapter number.
	 */
	@Override
	public String displayInfo() {
		String info = "";
		// Get the standard quest info from the parent class
		info += super.displayInfo() + "\nChapter Number: " + this.chapterNumber;
		return info;
	}

}