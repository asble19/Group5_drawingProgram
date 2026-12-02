import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class CircleButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;
  private MouseHandler mouseHandler;
  private UndoManager undoManager;
  private Point firstPoint;

  public CircleButton(UndoManager undoManager, View view, JPanel drawingPanel) {
    super("Circle");
    this.undoManager = undoManager;
    this.view = view;
    this.drawingPanel = drawingPanel;

    addActionListener(this);
    mouseHandler = new MouseHandler();
  }

  public void actionPerformed(ActionEvent event) {
    firstPoint = null;
    view.setPreviewCircle(null);
    view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));

    drawingPanel.addMouseListener(mouseHandler);
    drawingPanel.addMouseMotionListener(mouseHandler);
  }

  private class MouseHandler extends MouseAdapter {
    public void mouseClicked(MouseEvent event) {
      if (event.getButton() != MouseEvent.BUTTON1) {
        return;
      }

      if (firstPoint == null) {
        firstPoint = View.mapPoint(event.getPoint());
        view.setPreviewCircle(new Circle(firstPoint, firstPoint));
      } else {
        Point secondPoint = View.mapPoint(event.getPoint());

        Circle circle = new Circle(firstPoint, secondPoint);
        CircleCommand circleCommand = new CircleCommand(circle);

        undoManager.beginCommand(circleCommand);
        undoManager.endCommand(circleCommand);

        firstPoint = null;
        view.setPreviewCircle(null);

        drawingPanel.removeMouseListener(this);
        drawingPanel.removeMouseMotionListener(this);

        view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
      }
    }

    public void mouseMoved(MouseEvent event) {
      if (firstPoint != null) {
        Point currentPoint = View.mapPoint(event.getPoint());

        Circle preview = new Circle(firstPoint, currentPoint);
        view.setPreviewCircle(preview);
      }
    }

    public void mouseDragged(MouseEvent event) {
      // No action needed while drawing with mouse clicks.
    }
  }
}