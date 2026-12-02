import java.awt.*;

public class Circle extends Item {
  private Point center;
  private int radius;

  public Circle(Point point1, Point point2) {
    int centerX = Math.round((point1.x + point2.x) / 2.0f);
    int centerY = Math.round((point1.y + point2.y) / 2.0f);

    center = new Point(centerX, centerY);

    double diameter = distance(point1, point2);
    radius = (int) Math.round(diameter / 2.0);
  }

  public boolean includes(Point point) {
    return Math.abs(distance(center, point) - radius) < 10.0;
  }

  public void render(UIContext uiContext) {
    uiContext.drawCircle(center, radius);
  }

  public Point getCenter() {
    return center;
  }

  public int getRadius() {
    return radius;
  }
}