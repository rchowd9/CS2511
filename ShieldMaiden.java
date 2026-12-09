package gamecharacters;

public class ShieldMaiden extends GameCharacter 
{
    public ShieldMaiden() 
    {
        super();
    }

    @Override
    public void takeHit(int damage) 
    {
    	setCurrentHealth(getCurrentHealth() - damage);
        if (getCurrentHealth() <= 0) 
        {
            setCurrentHealth(0);
        }
        heal(10);
    }
    
    public boolean equals(Object obj) 
    {
        if (obj == null) 
        {
            return false;
        }
        if (!(obj instanceof ShieldMaiden)) 
        {
            return false;
        }
        ShieldMaiden other = (ShieldMaiden) obj;
        return this.currentHealth == other.currentHealth && this.idNumber == other.idNumber;
    }
}