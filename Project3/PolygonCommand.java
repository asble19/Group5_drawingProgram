public class PolygonCommand extends Command {
  private Polygon polygon;

  public PolygonCommand() {
    polygon = new Polygon();
  }

  public Polygon getPolygon() {
    return polygon;
  }

  public void execute() {
    model.addItem(polygon);
  }

  public boolean undo() {
    model.removeItem(polygon);
    return true;
  }

  public boolean redo() {
    execute();
    return true;
  }

  public boolean end() {
    if (polygon.getVertexCount() < 3) {
      model.removeItem(polygon);
      return false;
    }

    polygon.close();
    return true;
  }
}