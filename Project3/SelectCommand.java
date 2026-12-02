import java.awt.*;
import java.util.*;

public class SelectCommand extends Command {
  private Item item;
  private Point point;
  private boolean wasSelected;

  public SelectCommand(Point point) {
    this.point = point;
  }

  // Find an item at the clicked location.
  // Check selected items first so clicking one can deselect it.
  private Item findItem() {
    Enumeration enumeration = model.getSelectedItems();

    while (enumeration.hasMoreElements()) {
      Item current = (Item) enumeration.nextElement();

      if (current.includes(point)) {
        wasSelected = true;
        return current;
      }
    }

    enumeration = model.getItems();

    while (enumeration.hasMoreElements()) {
      Item current = (Item) enumeration.nextElement();

      if (current.includes(point)) {
        wasSelected = false;
        return current;
      }
    }

    return null;
  }

  public boolean hasItem() {
    item = findItem();
    return item != null;
  }

  public void execute() {
    if (item == null) {
      return;
    }

    if (wasSelected) {
      model.unSelect(item);
    } else {
      model.markSelected(item);
    }
  }

  public boolean undo() {
    if (item != null) {
      if (wasSelected) {
        model.markSelected(item);
      } else {
        model.unSelect(item);
      }
    }

    return true;
  }

  public boolean redo() {
    execute();
    return true;
  }
}