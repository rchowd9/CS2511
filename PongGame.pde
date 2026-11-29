int ballXPosition;
int ballYPosition;
int velocityX;
int velocityY;
int rad = 15;
int paddleWidth = 20;
int paddleHeight = 60;
int paddleXPos = 20;
int paddleYPos = height/2 - paddleHeight / 2;
void setup()
{
  size(800, 400);
  ballXPosition = width/2;
  ballYPosition = height/2;
  velocityX = 1;
  velocityY = -1;
}
void draw()
{
  background(0);
  rect(paddleXPos, paddleYPos, paddleWidth, paddleHeight);
  rect(780, mouseY, paddleWidth, paddleHeight);
  ellipse(ballXPosition, ballYPosition, rad * 2, rad * 2);
  ballXPosition = ballXPosition + velocityX;
  ballYPosition = ballYPosition + velocityY;
  
  if (ballYPosition + rad >= height || ballYPosition - rad <= 0)
  {
    velocityY = -velocityY;
  }
  
  if (ballXPosition + rad >= width || ballXPosition - rad <= 0)
  {
    velocityX = -velocityX;
  }
  
  if (ballXPosition > width / 2) 
  {
    if (ballYPosition > paddleYPos + paddleHeight / 2) 
    {
      paddleYPos += 1;
    } 
    else if (ballYPosition < paddleYPos + paddleHeight / 2) 
    {
      paddleYPos -= 1; 
    }
  }
}
