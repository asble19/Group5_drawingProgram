import java.awt.*;
public class Label extends Item {
  private Point startingPoint;
  private String text = "";
  public Label(Point point) {
    startingPoint = point;
  }
  public void addCharacter(char character) {
    text += character;
  }
  public void removeCharacter() {
    if (text.length() > 0) {
      text = text.substring(0, text.length() - 1);
    }
  }

  public boolean includes(Point point) {
    if (point == null || startingPoint == null) {
      return false;
    }

    // Get the width and height of the label text.
    Font font = new Font("Dialog", Font.PLAIN, 12);
    FontMetrics metrics = Toolkit.getDefaultToolkit().getFontMetrics(font);

    int width = metrics.stringWidth(text + "_");
    int height = metrics.getHeight();

    // The starting point represents the text baseline.
    Rectangle labelBounds = new Rectangle(
      startingPoint.x,
      startingPoint.y - metrics.getAscent(),
      Math.max(width, 8),
      height
    );

    return labelBounds.contains(point);
  }

 public void render(UIContext uiContext) {
   uiContext.drawLabel(text, startingPoint);
  }
  public String getText() {
    return text;
  }
  public Point getStartingPoint() {
    return startingPoint;
  }
}
