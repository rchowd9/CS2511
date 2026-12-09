  Grid myGrid;
  
  void setup()
  {
    size(500,500);
    myGrid = new Grid(50, width, height);
  }
  
 void draw()
 {
   background(255);
   myGrid.updateGameOfLife();
   for (int i = 0; i < myGrid.xDim; i++) 
   {
      for (int j = 0; j < myGrid.yDim; j++) 
      {
        myGrid.getSpace(i, j).drawSpace();
      }
   }
 }

void keyPressed()
{
  myGrid.updateGameOfLife();
}
