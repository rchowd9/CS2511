package gamecharacters;

public class PokemonCharacterClient 
{

	public static void main(String[] args) 
	{
		Pokemon pikachu = new Pokemon("Pikachu");
        Pokemon charmander = new Pokemon("Charmander");

        // Perform actions with Pikachu
        System.out.println("Pikachu's Actions:");
        pikachu.train();
        pikachu.learnMove("Thunderbolt");
        pikachu.battle(charmander);

        System.out.println();

        // Perform actions with Charmander
        System.out.println("Charmander's Actions:");
        charmander.train();
        charmander.learnMove("Ember");
        charmander.evolve();
        charmander.interactWithTrainer("Ash");
    }
}
