import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskStorage {

    private static final String FILE_NAME = "tasks.json";

   
    public static void saveTasks(List<Task> tasks) {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            fw.write("[\n"); 

            for (int i = 0; i < tasks.size(); i++) {
                fw.write(tasks.get(i).toJSON()); 
                if (i < tasks.size() - 1) {
                    fw.write(",\n"); 
                }
            }

            fw.write("\n]"); 
            System.out.println("Tasks saved to " + FILE_NAME + " successfully!");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }


    public static List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
           
            try (FileWriter fw = new FileWriter(FILE_NAME)) {
                fw.write("[]");
            } catch (IOException e) {
                System.out.println("Error creating new tasks file: " + e.getMessage());
            }
            return tasks; 
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                jsonBuilder.append(line);
            }

            String json = jsonBuilder.toString().trim();
            
            if (json.startsWith("[") && json.endsWith("]")) {
                json = json.substring(1, json.length() - 1);
            }

            if (json.isEmpty()) return tasks; 

            
            String[] taskJsons = json.split("\\},");
            for (int i = 0; i < taskJsons.length; i++) {
                String t = taskJsons[i];
                if (!t.endsWith("}")) t += "}";
                Task task = Task.fromJSON(t); 
                if (task != null) tasks.add(task);
            }

        } catch (IOException e) {
            System.out.println("Error reading tasks: " + e.getMessage());
        }

        return tasks;
    }
}