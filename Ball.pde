public class Ball
{
  private int xPos; //private means that the xPos can't be
  private int yPos;//set from outside this class file
  private int xVel;
  private int yVel;
  private int radius;
  
  //something to provide us with values for each of these
  //variables
  //CONSTRUCTOR-- lets us give initial values to the private variables
  public Ball(int i_xPos, int i_yPos, int i_xVel, int i_yVel, int i_rad)
  {
    xPos=i_xPos;
    yPos=i_yPos;
    xVel=i_xVel;
    yVel=i_yVel;
    radius= i_rad;
    
  }
  
  public void drawBall()
  {
    ellipse(xPos, yPos, radius, radius);
  }
  public void updateBall()
  {
    xPos+=xVel;
    yPos+=yVel;
    if(xPos+radius/2>700 || xPos-radius/2<0)
    {
      xVel=-xVel;
    }
    if(yPos+radius/2>700 || yPos-radius/2<0)
    {
      yVel=-yVel;
    }
    drawBall();
  }
}
