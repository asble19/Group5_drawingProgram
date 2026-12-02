import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Polygon extends Item {
  private List<Point> vertices;
  private boolean closed;
  private Point previewPoint;

  public Polygon() {
    vertices = new ArrayList<Point>();
    closed = false;
  }

  public void addVertex(Point point) {
    if (point != null && !closed) {
      vertices.add(new Point(point));
    }
  }

    public void setPreviewPoint(Point point) {
        previewPoint = point;
    }

  public void close() {
    if (vertices.size() >= 3) {
      closed = true;
    }
  }

  public boolean isClosed() {
    return closed;
  }

  public int getVertexCount() {
    return vertices.size();
  }

  public boolean includes(Point point) {
    if (point == null || vertices.isEmpty()) {
      return false;
    }

    // Check whether the click is close to any vertex.
    for (Point vertex : vertices) {
      if (distance(vertex, point) < 10.0) {
        return true;
      }
    }

    // Check whether the click is close to any line segment.
    for (int i = 0; i < vertices.size() - 1; i++) {
      if (distanceToSegment(point, vertices.get(i),
                            vertices.get(i + 1)) < 10.0) {
        return true;
      }
    }

    // Check the closing segment if the polygon is closed.
    if (closed && vertices.size() >= 3) {
      if (distanceToSegment(point, vertices.get(vertices.size() - 1),
                            vertices.get(0)) < 10.0) {
        return true;
      }
    }

    return false;
  }

  private double distanceToSegment(Point point, Point start, Point end) {
    double dx = end.x - start.x;
    double dy = end.y - start.y;

    if (dx == 0 && dy == 0) {
      return distance(point, start);
    }

    double t = ((point.x - start.x) * dx
              + (point.y - start.y) * dy)
              / (dx * dx + dy * dy);

    t = Math.max(0.0, Math.min(1.0, t));

    Point closest = new Point(
      (int) Math.round(start.x + t * dx),
      (int) Math.round(start.y + t * dy)
    );

    return distance(point, closest);
  }


    public void render(UIContext uiContext) {
    if (vertices.isEmpty()) {
        return;
    }

    // Draw a point when there is only one vertex.
    if (vertices.size() == 1) {
        uiContext.drawLine(vertices.get(0), vertices.get(0));
    }

    // Draw a line between each pair of consecutive vertices.
    for (int i = 0; i < vertices.size() - 1; i++) {
        uiContext.drawLine(vertices.get(i), vertices.get(i + 1));
    }

    // Connect the last vertex to the first when closed.
    if (closed && vertices.size() >= 3) {
        uiContext.drawLine(vertices.get(vertices.size() - 1),
                        vertices.get(0));
    }

    // Draw a temporary line from the last vertex to the mouse.
    if (!closed && previewPoint != null) {
        uiContext.drawLine(vertices.get(vertices.size() - 1), previewPoint);
    }
    }

}