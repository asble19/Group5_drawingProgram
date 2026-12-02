import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SelectButton extends JButton implements ActionListener {
  protected JPanel drawingPanel;
  protected View view;

  private MouseHandler mouseHandler;
  private UndoManager undoManager;

  public SelectButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
    super("Select");

    this.undoManager = undoManager;
    view = jFrame;
    drawingPanel = jPanel;

    mouseHandler = new MouseHandler();

    addActionListener(this);
  }

  public void actionPerformed(ActionEvent event) {
    view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));

    // Keep Select mode active for multiple selections.
    drawingPanel.addMouseListener(mouseHandler);
  }

  private class MouseHandler extends MouseAdapter {
    public void mouseClicked(MouseEvent event) {
      if (event.getButton() == MouseEvent.BUTTON1) {
        SelectCommand selectCommand =
          new SelectCommand(View.mapPoint(event.getPoint()));

        // Only create an undo command if an item was clicked.
        if (selectCommand.hasItem()) {
          undoManager.beginCommand(selectCommand);
          undoManager.endCommand(selectCommand);
        }
      }
    }
  }
}