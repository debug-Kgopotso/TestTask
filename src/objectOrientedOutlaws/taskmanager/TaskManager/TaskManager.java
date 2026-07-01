package objectOrientedOutlaws.taskmanager.TaskManager;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import objectOrientedOutlaws.task.Task.Task;
public class TaskManager{
    
   private List<Task> tasks;
    public TaskManager() {
        
        tasks = new ArrayList<>();
    }
    
    public List<Task> getTasks()
    {
        return tasks;
    }
    
    public void addTask(String title, boolean isCompleted, String priority)
    {
        Task task = new Task(title, priority);
        if(isCompleted) {
            task.markAsComplete();
        }
        tasks.add(task);
    }
    
    public void editTask(int index, String title, boolean isCompleted, String priority)
    {
        if(index >= 0 && index < tasks.size())
        {
            Task task = tasks.get(index);
            task.setTitle(title);
            task.setPriority(priority);
            
            if(isCompleted) {
                task.markAsComplete();
            } else {
                task.markAsIncomplete();
            }
        }
    }
    
    public void deleteTask(int index)
    {
        if(index >= 0 && index < tasks.size())
        {
            tasks.remove(index);
        }
    }
    
    public void markTaskAsCompleted(int index)
    {
        if(index >= 0 && index < tasks.size())
        {
            tasks.get(index).markAsComplete();
        }
    }
    
    public void markTaskAsIncomplete(int index)
    {
        if(index >= 0 && index < tasks.size())
        {
            tasks.get(index).markAsIncomplete();
        }
    }
    
    public void saveTasksToFile(String filename) throws IOException
    {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename)))
        {
            for (Task task: tasks)
            {
                writer.write(task.toString());
                writer.newLine();
            }
        }catch(IOException e)
        {
            System.out.println("Error saving tasks: " + e.getMessage());
            throw e; 
        }
    }
    
    public void loadTasksFromFile(String filename) throws FileNotFoundException, IOException
    {
        tasks.clear();
        try(BufferedReader reader = new BufferedReader(new FileReader(filename)))
        {
            String line;
            while((line = reader.readLine()) != null)
            {
                String[] parts = line.split(",");
                if(parts.length == 3) 
                {
                    Task task = new Task(parts[0], parts[1]);
                    if(Boolean.parseBoolean(parts[2]))
                    {
                        task.markAsComplete();
                    }
                    tasks.add(task);
                }
            }
        }catch(IOException e)
        {
            System.out.println("Error loading tasks: " + e.getMessage());
            throw e; 
        }
    }
    
    public void printAllTasks()
    {
        for(int i = 0; i < tasks.size(); i++)
        {
            System.out.println(i + ": " + tasks.get(i));
        }
    }
}