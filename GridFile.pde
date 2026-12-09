import java.util.Random;

public class Grid
{
  private Space[][] theWorld;
  private boolean [][] nextRound;
  private int xDim;
  private int yDim;
  
  public Grid(int side, int screenWidth, int screenHeight)
  {
        xDim = screenWidth / side;
        yDim = screenHeight / side;
        theWorld = new Space[xDim][yDim];
        nextRound = new boolean[xDim][yDim];
        
        Random random = new Random();
        for (int i = 0; i < xDim; i++) 
        {
            for (int j = 0; j < yDim; j++) 
            {
                boolean isAlive = random.nextDouble() < 0.3;
                theWorld[i][j] = new Space(i * side, j * side, side, isAlive);
            }
        }
  }
  
  public void setStrokeWeight(int pix)
  {
    strokeWeight(pix);
  }
  
  public void setStrokeColor(int red, int green, int blue)
  {
    stroke(color(red,green,blue));
  }
  
  public void updateGameOfLife()
  {
    for (int i = 0; i < xDim; i++) 
    {
            for (int j = 0; j < yDim; j++) 
            {
                int aliveNeighbors = countAliveNeighbors(i, j);
                if (theWorld[i][j].getisAlive()) 
                {
                    if (aliveNeighbors < 2 || aliveNeighbors > 3) 
                    {
                        nextRound[i][j] = false;
                    } 
                    else 
                    {
                        nextRound[i][j] = true; // Any live cell with two or three live neighbors lives on to the next generation
                    }
                } 
                else 
                {
                    if (aliveNeighbors == 3) 
                    {
                        nextRound[i][j] = true; // Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction
                    }
                }
            }
    }
    for (int i = 0; i < xDim; i++) 
    {
      for (int j = 0; j < yDim; j++) 
      {
                theWorld[i][j].setisAlive(nextRound[i][j]);
      }
    }
  }
  
  private int countAliveNeighbors(int x, int y) 
  {
        int count = 0;
        if (checkUp(x, y)) count++;
        if (checkDown(x, y)) count++;
        if (checkLeft(x, y)) count++;
        if (checkRight(x, y)) count++;
        if (checkUpRight(x, y)) count++;
        if (checkUpLeft(x, y)) count++;
        if (checkDownRight(x, y)) count++;
        if (checkDownLeft(x, y)) count++;
        return count;
  }
  
  private boolean checkUp(int x,int y)
  {
    return y - 1 >= 0 && theWorld[x][y - 1].getisAlive();
  }
  
  private boolean checkDown(int x,int y)
  {
    return y + 1 < yDim && theWorld[x][y + 1].getisAlive();
  }
  
  private boolean checkLeft(int x, int y) 
  {
        return x - 1 >= 0 && theWorld[x - 1][y].getisAlive();
  }
  private boolean checkRight(int x, int y) 
  {
        return x + 1 < xDim && theWorld[x + 1][y].getisAlive();
  }
  
  private boolean checkUpRight(int x, int y) 
  {
        return x + 1 < xDim && y - 1 >= 0 && theWorld[x + 1][y - 1].getisAlive();
  }

  private boolean checkUpLeft(int x, int y) 
  {
      return x - 1 >= 0 && y - 1 >= 0 && theWorld[x - 1][y - 1].getisAlive();
  }

  private boolean checkDownRight(int x, int y) 
  {
        return x + 1 < xDim && y + 1 < yDim && theWorld[x + 1][y + 1].getisAlive();
  }

  private boolean checkDownLeft(int x, int y) 
  {
        return x - 1 >= 0 && y + 1 < yDim && theWorld[x - 1][y + 1].getisAlive();
  }
  
  public int getXDim()
  {
    return xDim;
  }
  
  public int getYDim()
  {
    return yDim;
  }
  
  public Space getSpace(int x, int y)
  {
    return theWorld[x][y];
  }
}
