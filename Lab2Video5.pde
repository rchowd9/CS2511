void setup()
{
  size(500, 600);
}

void draw()
{
  for (int i = 0; i < 100; i++)
  {
    for (int j = 1; j < i; j++)
    {
      set(i, 300, color(255, 0, 0));
    }
  }
}