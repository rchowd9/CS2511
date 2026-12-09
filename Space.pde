public class Space
{
  private int xPos;
  private int yPos;
  private int side;
  private boolean isAlive;

  
  public Space(int xPos,int yPos, int side, boolean isAlive)
  {
    this.xPos = xPos;
    this.yPos = yPos;
    this.side = side;
    this.isAlive = isAlive;
  }
  
  public void setxpos(int xPos)
  {
    this.xPos = xPos;
  }
  
  public int getxpos()
  {
    return xPos;
  }
  
  public void setypos(int yPos)
  {
    this.yPos = yPos;
  }
  
  public int getYPos()
  {
    return yPos;
  }
  
  public void setside(int side)
  {
    this.side = side;
  }
  
  public int getside()
  {
    return side;
  }
  
  public void drawSpace()
  {
    if (isAlive)
    {
      fill(0);
    }
    else
    {
      fill(255);
    }
    square(xPos, yPos, side);
  }
  
  public boolean getisAlive()
  {
    return isAlive;
  }
  
  public void setisAlive(boolean value)
  {
    isAlive = value;
  }
}
