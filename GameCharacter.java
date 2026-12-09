package gamecharacters;
import java.util.Random;

abstract class GameCharacter 
{
	static int nextIdNumber = 0;
	public final int idNumber;
	int currentHealth;
	
	public GameCharacter()
	{
		idNumber = nextIdNumber;
		nextIdNumber++;
		currentHealth = 100;
	}
	
	public abstract void takeHit(int damage);
	
	public void heal(int amount) 
	{
        if (amount > 0) 
        {
            currentHealth += amount;
            if (currentHealth > 100) 
            {
            	currentHealth = 100;
            }
        }
	}
	
	public boolean isDead()
	{
		return currentHealth <= 0;
	}
	
	public static void fight(GameCharacter character1, GameCharacter character2) 
	{
        Random random = new Random();
        while (!character1.isDead() && !character2.isDead()) 
        {
            int damage = random.nextInt(10) + 1; // random damage between 1 and 10
            character2.takeHit(damage);
            if (!character2.isDead()) 
            {
                character1.takeHit(damage);
                character1.heal(10); // ShieldMaiden heals after each hit
            }
        }
	}
	
	public abstract boolean equals(Object obj);
	
	public int getIdNumber() 
	{
        return idNumber;
    }

    public int getCurrentHealth() 
    {
    	return currentHealth;
    }
    
    public void setCurrentHealth(int currentHealth) 
    {
        this.currentHealth = currentHealth;
    }
	
	public interface PokemonCharacter
	{
		void battle(PokemonCharacter opponent);
		void train();
		void evolve();
		void learnMove(String moveName);
		void useItem(String itemName);
		void interactWithTrainer(String trainerName);
		
	}
}
