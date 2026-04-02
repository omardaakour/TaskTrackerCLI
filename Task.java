import java.time.LocalDateTime;

public class Task {
int id;
String description;
String status;
String createdAt;
String updatedAt;
public  Task(int id,String description) {
	this.id=id;
	this.description=description;
	this.status="todo";
	this.createdAt=LocalDateTime.now().toString();
	this.updatedAt=LocalDateTime.now().toString();
}
public String toJSON() {
	 return "{\"id\":" + id + 
             ",\"description\":\"" + description + "\"" +
             ",\"status\":\"" + status + "\"" +
             ",\"createdAt\":\"" + createdAt + "\"" +
             ",\"updatedAt\":\"" + updatedAt + "\"" +
             "}";
}
public static Task fromJSON(String json) {
    try {
        // Remove braces and spaces
        json = json.trim();
        if (json.startsWith("{")) json = json.substring(1);
        if (json.endsWith("}")) json = json.substring(0, json.length() - 1);

        String[] parts = json.split(","); // split by commas
        int id = 0;
        String description = "";
        String status = "";
        String createdAt = "";
        String updatedAt = "";

        for (String part : parts) {
            String[] keyValue = part.split(":", 2);
            if (keyValue.length < 2) continue;
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "id": id = Integer.parseInt(value); break;
                case "description": description = value; break;
                case "status": status = value; break;
                case "createdAt": createdAt = value; break;
                case "updatedAt": updatedAt = value; break;
            }
        }

        Task t = new Task(id, description);
        t.status = status;
        t.createdAt = createdAt;
        t.updatedAt = updatedAt;
        return t;

    } catch (Exception e) {
        System.out.println("Error parsing JSON: " + json);
        return null;
    }
}
}
