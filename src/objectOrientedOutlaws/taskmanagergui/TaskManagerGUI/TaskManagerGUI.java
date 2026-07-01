package objectOrientedOutlaws.taskmanagergui.TaskManagerGUI;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import objectOrientedOutlaws.task.Task.Task;
import objectOrientedOutlaws.taskmanager.TaskManager.TaskManager;

public class TaskManagerGUI extends JFrame {
    
    private JTextField titleField, isCompletedField, priorityField;
    private JTextArea taskArea;
    private TaskManager taskManager;
    
    private void updateTaskArea() {
        StringBuilder sb = new StringBuilder();
        int index = 1;
        for(Task task : taskManager.getTasks()) {
            sb.append(index++).append(") ").append(task.toString()).append("\n");    
        }
        taskArea.setText(sb.toString());
    }
    
    private void clearFields() {
        titleField.setText("");
        isCompletedField.setText("");
        priorityField.setText("");
    }
    
    public TaskManagerGUI() {
        
        taskManager = new TaskManager();
        

        setTitle("Task & Productivity Manager");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5)); //6 rows, 2 cols, spacing
        
        JLabel titleLabel = new JLabel("Task:");
        titleField = new JTextField();
        
        JLabel isCompletedLabel = new JLabel("Completed (true/false):");
        isCompletedField = new JTextField();
        
        JLabel priorityLabel = new JLabel("Priority (High/Medium/Low): ");
        priorityField = new JTextField();
        

        JButton addButton = new JButton("Add Task");
        JButton saveButton = new JButton("Save to File");
        JButton loadButton = new JButton("Load from File");
        
        taskArea = new JTextArea(10,40);
        taskArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskArea);
        
        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(isCompletedLabel);
        panel.add(isCompletedField);
        panel.add(priorityLabel);
        panel.add(priorityField);
        panel.add(addButton);
        panel.add(saveButton);
        panel.add(loadButton);
        
        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               String title = titleField.getText();
               String isCompletedStr = isCompletedField.getText();
               String priority = priorityField.getText();
               
               if(!title.isEmpty() && !isCompletedStr.isEmpty() && !priority.isEmpty()) {
                   boolean isCompleted = Boolean.parseBoolean(isCompletedStr.toLowerCase());
                   taskManager.addTask(title, isCompleted, priority);
                   updateTaskArea();
                   clearFields();
               } else {
                   JOptionPane.showMessageDialog(null, "Please fill in all fields.");
               }
            }
        });
        
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    taskManager.saveTasksToFile("tasks.txt");
                    JOptionPane.showMessageDialog(null, "Tasks saved to file.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving tasks: " + ex.getMessage(), 
                                               "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    taskManager.loadTasksFromFile("tasks.txt");
                    updateTaskArea();
                    JOptionPane.showMessageDialog(null, "Tasks loaded from file.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error loading tasks: " + ex.getMessage(), 
                                               "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        setVisible(true);
    }
}