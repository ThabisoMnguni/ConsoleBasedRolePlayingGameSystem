import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.IOException; 
import java.util.ArrayList;
import java.util.InputMismatchException; 
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * The main class for the text-based adventure game.
 * <p>
 * This class serves as the game's entry point. It manages the 
 * main menu, player creation, loading existing players from save 
 * files, and the primary game loop.
 */
public class Game {

    /**
     * The constant name of the directory where player save files are stored.
     */
    private static final String SAVE_DIRECTORY = "saves";

    /**
     * The main entry point for the game.
     * <p>
     * This method initializes the game, prompts the user to either create a 
     * new player or load an existing one, and then enters the main game loop. 
     * The loop continues until the user chooses to save and exit.
     *
     * @param args Command-line arguments (not used in this application).
     */
    public static void main(String[] args) {
        Player player = null;
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome\n");

        // Main loop to handle player creation/loading
        boolean playerLoaded = false;
        while (!playerLoaded) {
            System.out.println("Are you a new player? Y/N?");
            String choice = input.nextLine().toLowerCase();

            if (choice.equals("y")) {
                player = createNewPlayer(input);
                if (player != null) {
                    playerLoaded = true; // Successfully created
                }
            } else if (choice.equals("n")) {
                player = loadExistingPlayer(input);
                if (player != null) {
                    playerLoaded = true; // Successfully loaded
                }
            } else {
                System.err.println("Invalid option. Please enter 'Y' or 'N'.");
            }
        }

        // --- GAME LOOP ---
        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("""
                    1. View Available Quests
                    2. Accept Quest
                    3. View Active Quests
                    4. Complete Quest
                    5. View Player Stats
                    6. View Inventory
                    7. View Achievements
                    8. Save and Exit
                    """);

            String option = input.nextLine();

            switch (option) {
                case "1":
                    String quests = player.showQuests();
                    if (quests != null) {
                        System.out.println("\n-- Available Quests --");
                        System.out.println(quests);
                    } else {
                        System.err.println("Quest error or no quests available.");
                    }
                    break;

                case "2":
                    System.out.println("\n-- Available Quests --");
                    System.out.println(player.showQuests());
                    System.out.println("Enter the ID of the quest you want to accept:");
                    try {
                        int qID = Integer.parseInt(input.nextLine()); 
                        player.acceptQuest(qID);
                        System.out.println("Quest " + qID + " accepted!");
                        saveGame(player); 
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid input. Please enter a number.");
                    }
                    break;

                case "3":
                    System.out.println("\n-- Active Quests --");
                    ArrayList<Quest> q = player.getActiveQuests();
                    if (q == null || q.isEmpty()) {
                        System.out.println("You have no active quests.");
                    } else {
                        for (Quest a : q) {
                            System.out.println(a.displayInfo() + "\n");
                        }
                    }
                    break;

                case "4":
                    System.out.println("\n-- Active Quests --");
                    ArrayList<Quest> a = player.getActiveQuests();
                    if (a == null || a.isEmpty()) {
                        System.out.println("You have no active quests.");
                    } else {
                        for (Quest v : a) {
                            System.out.println(v.displayInfo() + "\n");
                        }
                        System.out.println("Enter the id of the quest you want to finish:");
                        try {
                            int complete = Integer.parseInt(input.nextLine());
                            player.completeQuest(complete); // Assumes completeQuest checks if valid
                            saveGame(player); // Good! Save after a change.
                            System.out.println("Successfully completed the quest!");
                        } catch (NumberFormatException e) {
                             System.err.println("Invalid input. Please enter a number.");
                        }
                    }
                    break;

                case "5":
                    System.out.println("\n-- Player Stats --");
                    System.out.println(player.showPlayerInfo());
                    break;

                case "6":
                    System.out.println("Functionality not yet implemented.");
                    break;

                case "7_":
                    System.out.println("Functionality not yet implemented.");
                    break;

                case "8":
                    System.out.println("Saving game...");
                    saveGame(player);
                    System.out.println("Save complete!");
                    running = false; // Exit the loop
                    break;

                default:
                    System.err.println("Please choose a valid option (1-8).");
            }
        }

        System.out.println("\nThanks for playing, " + player.getName() + "!");
        input.close(); // Close the scanner at the very end
    }

    /**
     * Saves the current player's data to their save file.
     * <p>
     * This method overwrites the existing save file with the player's 
     * current stats (Level, EXP) and a list of their active quest IDs.
     * This ensures that progress is maintained between sessions.
     *
     * @param p The Player object whose data needs to be saved.
     */
    private static void saveGame(Player p) {
    	// This will create or overwrite the file
    	File saveFile = new File(SAVE_DIRECTORY, p.getName() + ".txt");
    	
    	try(PrintWriter pw = new PrintWriter(saveFile)){
    		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            pw.println(p.getName()+ " Saved " + LocalDateTime.now().format(formatter) + "\n");
            
            // Write the player stats (Level, EXP)
            pw.println(p.showPlayerInfo()); 
            
            
            // Write all active quests
            ArrayList<Quest> activeQuests = p.getActiveQuests();
            if (activeQuests != null && !activeQuests.isEmpty()) {
                pw.println(); // Add a blank line for readability
                for (Quest q : activeQuests) {
                    // This format MUST match what loadExistingPlayer expects
                    pw.println("Quest ID: " + q.getQuestID()); 
                }
            }
            
    	} catch (FileNotFoundException e) {
			System.err.println("Error: Could not save game for " + p.getName());
			e.printStackTrace();
		}
    }
    
    /**
     * Handles the creation of a new player.
     * <p>
     * Prompts for a name, checks if the save file already exists, 
     * and creates a new save file with default player stats.
     *
     * @param input The main game Scanner object.
     * @return A new Player object, or null if the user chooses to go back.
     */
    private static Player createNewPlayer(Scanner input) {
        while (true) {
            System.out.println("\nWe are going to create a save file for you.");
            System.out.println("What should we call you, warrior? (make sure it's unique)");
            System.out.println("**Enter 'b' to go back**");
            String name = input.nextLine();

            // Check if user wants to go back
            if (name.toLowerCase().equals("b")) {
                return null; 
            }
            
            if (name.trim().isEmpty()) {
                System.err.println("Name cannot be empty. Please try again.");
                continue;
            }

            // Check if save directory exists, create it if not
            File saveDir = new File(SAVE_DIRECTORY);
            if (!saveDir.exists()) {
                if (saveDir.mkdirs()) {
                    System.out.println("Created save directory.");
                } else {
                    System.err.println("Error: Could not create save directory!");
                    return null; // Critical error, can't save
                }
            }

            // Check if the specific player file already exists
            File newPlayerFile = new File(saveDir, name + ".txt");
            if (newPlayerFile.exists()) {
                System.err.println("This warrior already exists. Try another name.");
                // Loop continues, asking for a name again
            } else {
                // Name is unique, create the player
                System.out.println("We welcome you, " + name + "!");
                Player player = new Player(name); // Create the player object

                // Try to write the new save file
                try (PrintWriter pw = new PrintWriter(newPlayerFile)) {
                    // Use a standard format for the date
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    pw.println(name + " Created " + LocalDateTime.now().format(formatter) + "\n");
                    pw.println(player.showPlayerInfo()); // Write initial stats
                    
                    System.out.println("Save file created successfully!");
                    return player; // Success!

                } catch (FileNotFoundException e) {
                    System.err.println("Error creating save file: " + e.getMessage());
                    e.printStackTrace();
                    return null; // Failed to create file, go back
                }
            }
        }
    }

    /**
     * Handles loading an existing player.
     * <p>
     * Prompts for a player name, finds the corresponding save file,
     * and parses its data to set the player's stats and active quests.
     *
     * @param input The main game Scanner object.
     * @return A loaded Player object, or null if the file is not found or is corrupted.
     */
    private static Player loadExistingPlayer(Scanner input) {
        System.out.println("\nEnter your name:");
        String name = input.nextLine();

        File existingPlayerFile = new File(SAVE_DIRECTORY, name + ".txt");

        if (!existingPlayerFile.exists()) {
            System.err.println("No save file found for '" + name + "'.");
            return null; // Go back to the main Y/N prompt
        }

        // File exists, let's try to load it
        try (Scanner scan = new Scanner(existingPlayerFile)) {
            System.out.println("Welcome back, " + name + "!");
            Player player = new Player(name);
            int level = 0;
            int exp = 0;
            
            while (scan.hasNextLine()) {
                String line = scan.nextLine().trim();

                if (line.isEmpty() || line.startsWith(name + " Created") || line.startsWith(name + " Saved")) {
                    continue; // Skip empty lines or the header
                }
                
                String[] parts = line.split(":", 2); 
                if (parts.length < 2) continue; // Skip lines without a ':'

                String key = parts[0].trim();
                String value = parts[1].trim();

                if (key.equals("Level")) {
                    level = Integer.parseInt(value);
                } else if (key.equals("EXP")) {
                    exp = Integer.parseInt(value);
                } else if(key.equals("Quest ID")) {
                	int id = Integer.parseInt(value);
                	Quest temp = player.getQuest(id);
                	if (temp != null) {
                	    temp.setAccepted(true); // Mark quest as active
                	} else {
                	    System.err.println("Warning: Save file contains unknown Quest ID: " + id);
                	}
                }
            }

            // Set the loaded stats on the player object
            player.setLevel(level);
            player.setExp(exp); 
            
            System.out.println("\n-- Loaded Stats --");
            System.out.println(player.showPlayerInfo());
            return player; // Success!

        } catch (FileNotFoundException e) {
            // This should not happen because we already checked file.exists()
            System.err.println("Error: File disappeared! " + e.getMessage());
            return null;
        } catch (NumberFormatException e) {
            System.err.println("Error: Save file is corrupted! Could not read stats.");
            return null;
        }
    }
}