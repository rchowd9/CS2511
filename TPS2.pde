void setup() //once when we hit play
{
  size(400, 500);
}

void draw()// 60 times a second
{
  if(mouseX > 300)
  {
    background(255, 0, 0);
  }
  else if(mouseX > 200)
  {
    background(0, 255, 0);
  }
  else if(mouseX > 100)
  {
    background(100, 200, 100);
  }
  else
  {
    background(100, 0, 150);
  }
}