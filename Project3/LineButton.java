import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class LineButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;

  private MouseHandler mouseHandler;
  private LineCommand lineCommand;
  private UndoManager undoManager;

  public LineButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
    super("Line");

    this.undoManager = undoManager;
    addActionListener(this);

    view = jFrame;
    drawingPanel = jPanel;

    mouseHandler = new MouseHandler();
  }

  public void actionPerformed(ActionEvent event) {
    mouseHandler.reset();

    view.setPreviewLine(null);
    view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));

    drawingPanel.addMouseListener(mouseHandler);
    drawingPanel.addMouseMotionListener(mouseHandler);
  }

  private class MouseHandler extends MouseAdapter {
    private int pointCount = 0;
    private Point firstPoint;

    public void reset() {
      pointCount = 0;
      firstPoint = null;
      lineCommand = null;
    }

    public void mouseClicked(MouseEvent event) {
      if (event.getButton() != MouseEvent.BUTTON1) {
        return;
      }

      if (++pointCount == 1) {
        firstPoint = View.mapPoint(event.getPoint());

        lineCommand = new LineCommand(firstPoint);
        undoManager.beginCommand(lineCommand);

        view.setPreviewLine(new Line(firstPoint, firstPoint));

      } else if (pointCount == 2) {
        Point secondPoint = View.mapPoint(event.getPoint());

        lineCommand.setLinePoint(secondPoint);

        view.setPreviewLine(null);

        drawingPanel.removeMouseListener(this);
        drawingPanel.removeMouseMotionListener(this);

        view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

        undoManager.endCommand(lineCommand);

        reset();
      }
    }

    public void mouseMoved(MouseEvent event) {
      if (firstPoint != null) {
        Point currentPoint = View.mapPoint(event.getPoint());

        view.setPreviewLine(new Line(firstPoint, currentPoint));
      }
    }
  }
}