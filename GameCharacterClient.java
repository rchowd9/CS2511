package gamecharacters;

public class GameCharacterClient 
{

	public static void main(String[] args) 
	{
		// Create two game characters: Subaru (Dragon) and Tsunade (ShieldMaiden)
        GameCharacter subaru = new Dragon();
        GameCharacter tsunade = new ShieldMaiden();
        
        // Print initial status
        System.out.println("Initial status:");
        System.out.println("Subaru (Dragon) is dead: " + subaru.isDead());
        System.out.println("Subaru (Dragon)'s id number: " + subaru.getIdNumber());
        System.out.println("Subaru (Dragon)'s health: " + subaru.getCurrentHealth());

        System.out.println("Tsunade (ShieldMaiden) is dead: " + tsunade.isDead());
        System.out.println("Tsunade (ShieldMaiden)'s id number: " + tsunade.getIdNumber());
        System.out.println("Tsunade (ShieldMaiden)'s health: " + tsunade.getCurrentHealth());
        System.out.println();

        // Perform a fight between the characters
        GameCharacter.fight(subaru, tsunade);

        // Print final status after battle
        System.out.println("Final status after battle:");
        System.out.println("Subaru (Dragon) is dead: " + subaru.isDead());
        System.out.println("Subaru (Dragon)'s id number: " + subaru.getIdNumber());
        System.out.println("Subaru (Dragon)'s health: " + subaru.getCurrentHealth());

        System.out.println("Tsunade (ShieldMaiden) is dead: " + tsunade.isDead());
        System.out.println("Tsunade (ShieldMaiden)'s id number: " + tsunade.getIdNumber());
        System.out.println("Tsunade (ShieldMaiden)'s health: " + tsunade.getCurrentHealth());

        // Check if Subaru and Tsunade are equal based on health and idNumber
        System.out.println("Subaru (Dragon) equals Tsunade (ShieldMaiden): " + subaru.equals(tsunade));

        // Create a new Dragon with the same idNumber and health as the previous one
        GameCharacter newDragon = new Dragon();
        newDragon.setCurrentHealth(subaru.getCurrentHealth());

        // Check if the new Dragon is equal to the original Dragon
        System.out.println("New Dragon equals original Dragon: " + newDragon.equals(subaru));
    }
}
