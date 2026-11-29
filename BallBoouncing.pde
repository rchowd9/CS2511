int x;
Ball y;
Ball t;

void setup()
{
  size(700,700);
  x=15;
  y= new Ball(width/2, height/2, 1, -2, 30); //invoking the constructor
  t= new Ball(width/2-40, height/2 +30, 2,1,40);
}

void draw()
{
  background(0);
  y.updateBall();
  t.updateBall();
  
}
