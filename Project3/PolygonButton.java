import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class PolygonButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;

  private MouseHandler mouseHandler;
  private UndoManager undoManager;
  private PolygonCommand polygonCommand;

  public PolygonButton(UndoManager undoManager, View view,
                       JPanel drawingPanel) {
    super("Polygon");

    this.undoManager = undoManager;
    this.view = view;
    this.drawingPanel = drawingPanel;

    addActionListener(this);
    mouseHandler = new MouseHandler();
  }

  public void actionPerformed(ActionEvent event) {
    // Cancel an unfinished polygon if another drawing tool is selected.
    if (polygonCommand != null) {
      polygonCommand.undo();
      undoManager.cancelCommand();
      polygonCommand = null;
    }

    drawingPanel.removeMouseListener(mouseHandler);
    drawingPanel.removeMouseMotionListener(mouseHandler);

    view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));

    drawingPanel.addMouseListener(mouseHandler);
    drawingPanel.addMouseMotionListener(mouseHandler);
  }

  private class MouseHandler extends MouseAdapter {

    public void mouseClicked(MouseEvent event) {

      // Left-click adds a vertex.
      if (event.getButton() == MouseEvent.BUTTON1) {
        Point point = View.mapPoint(event.getPoint());

        if (polygonCommand == null) {
          polygonCommand = new PolygonCommand();
          polygonCommand.getPolygon().addVertex(point);

          undoManager.beginCommand(polygonCommand);
        } else {
          polygonCommand.getPolygon().addVertex(point);
          polygonCommand.getPolygon().setPreviewPoint(null);
          view.refresh();
        }
      }

      // Right-click closes and finishes the polygon.
      else if (event.getButton() == MouseEvent.BUTTON3) {
        if (polygonCommand != null) {

          if (polygonCommand.getPolygon().getVertexCount() >= 3) {
            undoManager.endCommand(polygonCommand);
          } else {
            polygonCommand.undo();
            undoManager.cancelCommand();
          }

          polygonCommand = null;
          drawingPanel.removeMouseListener(this);
          drawingPanel.removeMouseMotionListener(this);
          view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        }
      }
    }

    // Update the temporary line as the mouse moves.
    public void mouseMoved(MouseEvent event) {
      if (polygonCommand != null) {
        Point point = View.mapPoint(event.getPoint());

        polygonCommand.getPolygon().setPreviewPoint(point);
        view.refresh();
      }
    }
  }
}