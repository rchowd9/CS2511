package gamecharacters;

public class Pokemon implements GameCharacter.PokemonCharacter 
{
    private String name;

    public Pokemon(String name) 
    {
        this.name = name;
    }

    @Override
    public void battle(GameCharacter.PokemonCharacter opponent) 
    {
        System.out.println(name + " is battling " + ((Pokemon)opponent).name);
    }

    @Override
    public void train() 
    {
        System.out.println(name + " is training");
    }

    @Override
    public void evolve() 
    {
        System.out.println(name + " is evolving!");
    }

    @Override
    public void learnMove(String moveName) 
    {
        System.out.println(name + " learned move: " + moveName);
    }

    @Override
    public void useItem(String itemName) 
    {
        System.out.println(name + " used item: " + itemName);
    }

    @Override
    public void interactWithTrainer(String trainerName) 
    {
        System.out.println(name + " interacted with trainer: " + trainerName);
    }
}
