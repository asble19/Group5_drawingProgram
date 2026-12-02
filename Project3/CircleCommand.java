public class CircleCommand extends Command {
  private Circle circle;

  public CircleCommand(Circle circle) {
    this.circle = circle;
  }

  public void execute() {
    model.addItem(circle);
  }

  public boolean undo() {
    model.removeItem(circle);
    return true;
  }

  public boolean redo() {
    execute();
    return true;
  }
}