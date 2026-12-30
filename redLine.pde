void setup() 
{
  size(400, 400);
  background(255); // Set background to white
  stroke(255, 0, 0); // Set stroke color to red
  int x = 0; // Starting x-coordinate
  int y = 0; // Starting y-coordinate
  
  // Draw the diagonal line
  while (x < width && y < height) 
{
    set(x, y, color(255, 0, 0)); // Set pixel color to red
    x++; // Move to the next column
    y++; // Move to the next row
}
  
  // Update the display to show the changes
  updatePixels();
}
