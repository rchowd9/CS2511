package gamecharacters;

public class Dragon extends GameCharacter 
{
    public Dragon() 
    {
        super();
    }

    @Override
    public void takeHit(int damage) 
    {
    	setCurrentHealth(getCurrentHealth() - damage / 2);
        if (getCurrentHealth() <= 0) 
        {
            setCurrentHealth(0);
        }
    }
    
    public boolean equals(Object obj) 
    {
        if (obj == null) 
        {
            return false;
        }
        if (!(obj instanceof Dragon)) 
        {
            return false;
        }
        Dragon other = (Dragon) obj;
        return this.currentHealth == other.currentHealth && this.idNumber == other.idNumber;
    }

}
