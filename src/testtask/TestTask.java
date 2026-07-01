package testtask;
import javax.swing.SwingUtilities;
import objectOrientedOutlaws.taskmanagergui.TaskManagerGUI.TaskManagerGUI;

public class TestTask {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TaskManagerGUI();
            }
        });
    }
}