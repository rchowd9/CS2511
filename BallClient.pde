Ball first;
void setup()
{
  size(400, 400);
  first = new Ball(50, 60, -2, 3, 30);
  System.out.println(first);
  if (first.setXPos(-95))
  {
    System.out.println("it set");
  }
  else
  {
    System.out.println("set failed");
  }
  System.out.println("it set");
}

void draw()
{
  background(255);
  first.Update();
  first.drawBall(this);
}
