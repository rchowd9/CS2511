**
int x;

void setup()
{
  size(500,500);
  
}
void draw()
{
  if(mouseX>width/2)
  {
    background(255,0,0); // Red if mouse is in RH
  }
  if(mouseY>height/2)
  {
    background(0,255,0); // Green if mouse is in BH
  }
  else
  {
    background(0,0,255); Blue if mouse is in top left
  }
}
**
int x;

void setup()
{
  size(500,500);
  
}
void draw()
{
  if(mouseX>width/2)
  {
    background(255,0,0); Red in RH
  }
  else if(mouseY>height/2)
  {
    background(0,255,0); Green in BH
  }
  else
  {
    background(0,0,255); Blue in TL
  }
}
**
